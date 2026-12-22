package http.server.processors;

import http.server.HttpRequest;
import http.server.HttpResponse;

import java.io.IOException;
import java.io.OutputStream;

public class DefaultNotFoundRequestProcessor implements RequestProcessor {
    @Override
    public void process(HttpRequest httpRequest, OutputStream outputStream) throws IOException {
        HttpResponse httpResponse = new HttpResponse(
                404,
                "Not Found",
                "text/html",
                "<html><body><h1>Page not found</h1></body></html>"
        );
        httpResponse.send(outputStream);
    }
}
