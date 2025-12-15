package ar.com.rulesengine.engine.core;

import ar.com.rulesengine.engine.entities.Rule;
import ar.com.rulesengine.engine.entities.RuleCondition;
import ar.com.rulesengine.engine.entities.RuleGroup;
import ar.com.rulesengine.engine.enums.LogicalOperator;
import ar.com.rulesengine.engine.enums.RuleEffect;
import org.springframework.stereotype.Component;

import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

@Component
public class RuleEngine {

    private final AttributeResolver resolver = new AttributeResolver();
    private final OperatorEvaluator operatorEvaluator = new OperatorEvaluator();

    public Set<String> getAllowedActions(Collection<String> actions, List<Rule> rules, Map<String, Object> ctx) {
        Set<String> allowed = new HashSet<>();

        for (String action : actions) {
            if (isAllowed(action, rules, ctx)) {
                allowed.add(action);
            }
        }
        return allowed;
    }

    public boolean isAllowed(String action, List<Rule> rules, Map<String, Object> ctx) {

        List<Rule> applicable = rules.stream()
                .filter(r -> r.getAction().equals(action))
                .filter(r -> ruleApplies(r, ctx))
                .toList();

        Map<Integer, List<Rule>> bySpecificity = applicable.stream()
                .collect(Collectors.groupingBy(this::specificity));

        for (int level : List.of(3, 2, 1, 0)) {
            List<Rule> scoped = bySpecificity.get(level);
            if (scoped == null || scoped.isEmpty()) {
                continue;
            }

            // DENY siempre tiene precedencia.
            if (matchesEffect(scoped, RuleEffect.DENY, ctx)) {
                return false;
            }

            // ALLOW solo si no tiene DENY
            if (matchesEffect(scoped, RuleEffect.ALLOW, ctx)) {
                return true;
            }
            // Si llego aqui no tiene sentido continuar el bucle
            return false;
        }
        return false;
    }

    private boolean matchesEffect(List<Rule> rules, RuleEffect effect, Map<String, Object> ctx) {
        return rules.stream()
                .filter(r -> r.getEffect() == effect)
                .anyMatch(r -> evaluateRule(r, ctx));
    }

    private boolean evaluateRule(Rule rule, Map<String, Object> ctx) {
        // OR entre grupos
        return rule.getRuleGroups().stream()
                .anyMatch(group -> evaluateGroup(group, ctx));
    }

    private boolean evaluateGroup(RuleGroup group, Map<String, Object> ctx) {
        if (group.getOperator() == LogicalOperator.AND) {
            return group.getConditions().stream()
                    .allMatch(condition -> evaluateCondition(condition, ctx));
        }

        return group.getConditions().stream()
                .anyMatch(condition -> evaluateCondition(condition, ctx));
    }

    private boolean evaluateCondition(RuleCondition condition, Map<String, Object> ctx) {
        Object left = resolver.resolve(ctx, condition.getAttribute());
        Object right = resolver.resolveCompareValue(ctx, condition.getCompareValue());

        return operatorEvaluator.evaluate(condition.getOperator(), left, right);
    }


    private boolean ruleApplies(Rule rule, Map<String, Object> ctx) {

        // Aplica reglas para el rol especifico + reglas globales
        if (rule.getRole() != null) {
            Object userRole = resolver.resolve(ctx, "loggedUser.roles");
            if (userRole == null || !contains(rule.getRole(), userRole.toString())) {
                return false;
            }
        }

        // Aplica reglas para el canal especifico + reglas globales
        if (rule.getChannel() != null) {
            Object channel = resolver.resolve(ctx, "caso.canalId");
            if (channel == null || !contains(rule.getChannel(), channel.toString())) {
                return false;
            }
        }

        return true;
    }


    private boolean contains(String csv, String value) {
        for (String v : csv.split(",")) {
            if (v.trim().equals(value)) {
                return true;
            }
        }
        return false;
    }


    // La idea es que el CANAL tenga mas peso que el ROL en la tabla
    // para tener un resultado deterministico
    private int specificity(Rule rule) {
        int score = 0;

        if (rule.getChannel() != null) score += 2;
        if (rule.getRole() != null) score += 1;

        return score;
    }

}
