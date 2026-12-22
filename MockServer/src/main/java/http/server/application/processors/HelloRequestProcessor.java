package http.server.application.processors;

import http.server.HttpRequest;
import http.server.HttpResponse;
import http.server.processors.RequestProcessor;

import java.io.IOException;
import java.io.OutputStream;

public class HelloRequestProcessor implements RequestProcessor {
    @Override
    public void process(HttpRequest httpRequest, OutputStream outputStream) throws IOException {

        HttpResponse httpResponse = new HttpResponse(
                200,
                "OK",
                "text/html",
                "<html><body><h1>Hello World!</h1><h2>Demo course Java Developer</h2></body></html>"
        );
        httpResponse.send(outputStream);
    }
}
