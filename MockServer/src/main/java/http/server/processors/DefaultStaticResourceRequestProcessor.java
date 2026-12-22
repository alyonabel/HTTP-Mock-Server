package http.server.processors;

import http.server.HttpRequest;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public class DefaultStaticResourceRequestProcessor implements RequestProcessor {
    @Override
    public void process(HttpRequest httpRequest, OutputStream outputStream) throws IOException {
        String filename = httpRequest.getUri().substring(1);
        byte[] buffer = Files.readAllBytes(Path.of("Homeworks", "static", filename));

        String response = "" + "HTTP/1.1 200 OK\r\n" + "Content-Length: " + buffer.length + "\r\n"+ "\r\n";
        outputStream.write(response.getBytes(StandardCharsets.UTF_8));
        outputStream.write(buffer);
    }
}
