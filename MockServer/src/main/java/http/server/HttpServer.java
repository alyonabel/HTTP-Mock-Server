package http.server;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class HttpServer {

    private final int port;
    private final Dispatcher dispatcher;
    private final ExecutorService executorService = Executors.newFixedThreadPool(5);

    private static final Logger logger =
            LogManager.getLogger(HttpServer.class);

    public HttpServer(int port) {
        this.port = port;
        this.dispatcher = new Dispatcher();
    }

    public void start() {
        try (ServerSocket serverSocket = new ServerSocket(port)) {
            logger.info("Сервер запущен на порту: {}", port);
            while (true) {
                Socket socket = serverSocket.accept();
                logger.info("Клиент подключился");
                executorService.execute(() -> {
                    try (socket) {
                        logger.debug("Начало обработки, имя потока: {}", Thread.currentThread().getName());
                        byte[] buffer = new byte[8192];
                        int n = socket.getInputStream().read(buffer);
                        if (n < 1) {
                            logger.warn("Получен пустой запрос, длина: {}", n);
                            return;
                        }
                        String rawRequest = new String(buffer, 0, n);
                        HttpRequest request = new HttpRequest(rawRequest);
                        request.info(true);

                        //Возврат ответа на запрос клиента (браузера)
                        dispatcher.execute(request, socket.getOutputStream());

                    } catch (IOException e) {
                        logger.error("Ошибка обработки соединения с клиентом", e);
                    }
                });
            }
        } catch (Exception e) {
            logger.fatal("Работа HTTP-сервера прервана", e);
        } finally {
            executorService.shutdown();
            logger.info("Приём новых подключений прекращён");
        }
    }
}


