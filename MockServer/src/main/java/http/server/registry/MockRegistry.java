package http.server.registry;

import http.server.models.MockDefinition;

import java.util.Collection;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class MockRegistry {

    private Map<String, MockDefinition> mocks = new ConcurrentHashMap<>();

    public void register(MockDefinition mockDefinition) {

    }

    public MockDefinition find() {
        return null;
    }

    public Collection<MockDefinition> getAll() {
        return null;
    }
}
