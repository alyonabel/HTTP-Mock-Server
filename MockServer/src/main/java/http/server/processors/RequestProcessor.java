package http.server.processors;

import http.server.HttpRequest;

import java.io.IOException;
import java.io.OutputStream;

public interface RequestProcessor {
    void process(HttpRequest httpRequest, OutputStream outputStream) throws IOException;
}
