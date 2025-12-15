package ar.com.rulesengine.engine.core;

import ar.com.rulesengine.engine.enums.OperatorRule;

import java.util.Collection;
import java.util.Objects;
import java.util.regex.Pattern;

public class OperatorEvaluator {

    // TODO: Mejorar el estilo. Se podria ir por polimorfismo o por strategy y separar responsabilidades
    public boolean evaluate(OperatorRule operator, Object left, Object right) {

        return switch (operator) {
            case EQUALS -> equals(left, right);
            case NOT_EQUALS -> !equals(left, right);

            case IN -> in(left, right);
            case NOT_IN -> !in(left, right);

            case REGEX -> regex(left, right);
            case CONTAINS -> contains(left, right);

            case GT -> compare(left, right) > 0;
            case GTE -> compare(left, right) >= 0;
            case LT -> compare(left, right) < 0;
            case LTE -> compare(left, right) <= 0;

            case IS_NULL -> left == null;
            case NOT_NULL -> left != null;
        };
    }

    private boolean equals(Object left, Object right) {
        return Objects.equals(left, right);
    }

    private boolean in(Object left, Object right) {
        if (left == null || right == null) return false;

        if (right instanceof Collection<?> col) {
            return col.contains(left);
        }

        String[] values = right.toString().split(",");
        for (String v : values) {
            if (left.toString().equals(v.trim())) {
                return true;
            }
        }
        return false;
    }


    private boolean regex(Object left, Object right) {
        if (left == null || right == null) return false;
        return Pattern.matches(right.toString(), left.toString());
    }

    private int compare(Object left, Object right) {

        if (left == null || right == null) {
            throw new IllegalArgumentException("Cannot compare null values");
        }

        if (!(left instanceof Comparable<?> comparableLeft)) {
            throw new IllegalArgumentException("Left value is not comparable: " + left.getClass());
        }

        if (!left.getClass().isAssignableFrom(right.getClass())) {
            throw new IllegalArgumentException("Incompatible types: " + left.getClass() + " vs " + right.getClass());
        }

        @SuppressWarnings("unchecked")
        Comparable<Object> l = (Comparable<Object>) comparableLeft;

        return l.compareTo(right);
    }

    private boolean contains(Object left, Object right) {
        if (left == null || right == null) return false;
        return left.toString().contains(right.toString());
    }
}
