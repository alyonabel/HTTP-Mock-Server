package http.server.processors;

import http.server.HttpRequest;
import http.server.HttpResponse;

import java.io.IOException;
import java.io.OutputStream;

public class DefaultInternalServerErrorRequestProcessor implements RequestProcessor {
    @Override
    public void process(HttpRequest httpRequest, OutputStream outputStream) throws IOException {

        HttpResponse httpResponse = new HttpResponse(
                500,
                "Internal Server Error",
                "text/html",
                "<html><body><h1>Internal Server Error</h1></body></html>"
        );
        httpResponse.send(outputStream);
    }
}
