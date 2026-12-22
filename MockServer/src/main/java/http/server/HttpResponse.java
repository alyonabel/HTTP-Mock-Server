package http.server;

import com.google.gson.Gson;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;

public class HttpResponse {

    private final int statusCode;
    private final String statusMessage;
    private final String contentType;
    private final String body;

    public HttpResponse(int statusCode, String statusMessage, String contentType, String body) {
        this.statusCode = statusCode;
        this.statusMessage = statusMessage;
        this.contentType = contentType;
        this.body = body;
    }

    public HttpResponse(int statusCode, String statusMessage, Object body) {
        this(statusCode, statusMessage, "application/json",
                new Gson().toJson(body));
    }

    public int getStatusCode() {
        return statusCode;
    }

    public String getStatusMessage() {
        return statusMessage;
    }

    public String getContentType() {
        return contentType;
    }

    public String getBody() {
        return body;
    }

    public String build() {
        int contentLength = body.getBytes(StandardCharsets.UTF_8).length;
        return "HTTP/1.1 " + statusCode + " " + statusMessage + "\r\n" +
                "Content-Type: " + contentType + "\r\n" +
                "Content-Length: " + contentLength + "\r\n" +
                "\r\n" + body;
    }

    public void send(OutputStream outputStream) throws IOException {
        outputStream.write(build().getBytes(StandardCharsets.UTF_8));
    }
}
