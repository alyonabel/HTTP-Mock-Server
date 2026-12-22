package http.server.processors;

import http.server.HttpRequest;

import java.io.IOException;
import java.io.OutputStream;

public class MockRequestProcessor implements RequestProcessor{
    @Override
    public void process(HttpRequest httpRequest, OutputStream outputStream) throws IOException {

    }
}
