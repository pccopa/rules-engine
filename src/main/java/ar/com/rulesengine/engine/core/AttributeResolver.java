package ar.com.rulesengine.engine.core;

import java.util.Map;

public class AttributeResolver {

    public Object resolve(Map<String, Object> ctx, String path) {
        if (ctx == null || path == null || path.isBlank()) {
            return null;
        }

        String[] parts = path.split("\\.");
        Object current = ctx;

        for (String part : parts) {
            if (!(current instanceof Map<?, ?> map)) {
                return null;
            }
            current = map.get(part);
            if (current == null) {
                return null;
            }
        }

        return current;
    }

    public Object resolveCompareValue(Map<String, Object> ctx, String value) {
        if (value == null) {
            return null;
        }

        if (isContextVariable(value)) {
            String path = extractPath(value);
            return resolve(ctx, path);
        }

        return value;
    }

    private boolean isContextVariable(String value) {
        return value.startsWith("${") && value.endsWith("}");
    }

    private String extractPath(String value) {
        return value.substring(2, value.length() - 1);
    }
}

