package http.server.models;

import com.google.gson.JsonElement;

public record MockDefinition(
        String method,
        String uri,
        int statusCode,
        String contentType,
        JsonElement body,
        long delayMs
) {
}
