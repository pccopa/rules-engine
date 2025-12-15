package ar.com.rulesengine.engine.core;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.temporal.ChronoField;
import java.time.temporal.TemporalAccessor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ContextFlattener {
    private static final List<DateTimeFormatter> DATE_FORMATTERS = List.of(
            DateTimeFormatter.ISO_OFFSET_DATE_TIME,
            DateTimeFormatter.ISO_DATE_TIME,
            DateTimeFormatter.ISO_LOCAL_DATE_TIME,
            DateTimeFormatter.ISO_LOCAL_DATE
    );

    public static Map<String, Object> flatten(Object source, String prefix, ObjectMapper mapper) {

        Map<String, Object> result = new HashMap<>();

        if (source == null) { return result; }

        JsonNode node = mapper.valueToTree(source);
        flattenNode(node, prefix, result);

        return result;
    }

    private static void flattenNode(JsonNode node, String path, Map<String, Object> result) {

        if (node == null || node.isNull()) {
            result.put(path, null);
            return;
        }


        if (node.isValueNode()) {
            result.put(path, extractValue(node));
            return;
        }


        if (node.isArray()) {
            List<Object> list = new ArrayList<>();
            for (JsonNode n : node) {
                list.add(extractValue(n));
            }
            result.put(path, list);
            return;
        }

        // Recorrido recursivo para propiedades del context
        node.properties().forEach(entry -> {
            String newPath = (path == null || path.isEmpty())
                    ? entry.getKey()
                    : path + "." + entry.getKey();

            flattenNode(entry.getValue(), newPath, result);
        });
    }

    private static Object extractValue(JsonNode node) {
        if (node.isBoolean()) { return node.asBoolean(); }
        if (node.isInt()) { return node.asInt(); }
        if (node.isLong()) { return node.asLong(); }
        if (node.isDouble() || node.isFloat() || node.isBigDecimal()) { return node.decimalValue(); }
        if (node.isNull()) { return null; }
        if (node.isTextual()) { return parseText(node.textValue());}
        // fail-safe fallback
        return node.toString();
    }


    // TODO: Mejorar esto
    private static Object parseText(String value) {
        for (DateTimeFormatter formatter : DATE_FORMATTERS) {
            try {
                TemporalAccessor ta = formatter.parse(value);
                if (ta.isSupported(ChronoField.HOUR_OF_DAY)) {
                    if (ta.isSupported(ChronoField.OFFSET_SECONDS)) {
                        return OffsetDateTime.parse(value, formatter);
                    }
                    return LocalDateTime.parse(value, formatter);
                }
                return LocalDate.parse(value, formatter);
            } catch (DateTimeParseException ignored) {}
        }
        return value;
    }
}
