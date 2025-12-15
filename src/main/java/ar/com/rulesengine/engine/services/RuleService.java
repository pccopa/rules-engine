package ar.com.rulesengine.engine.services;

import ar.com.rulesengine.engine.core.RuleEngine;
import ar.com.rulesengine.engine.model.RuleContextBuilder;
import ar.com.rulesengine.engine.entities.Rule;
import ar.com.rulesengine.engine.repositories.DecisionRuleRepository;
import ar.com.rulesengine.pdc.Caso;
import ar.com.rulesengine.pdc.Usuario;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class RuleService {

    private final DecisionRuleRepository repository;
    private final RuleEngine ruleEngine;
    private final RuleContextBuilder contextBuilder;

    public List<Rule> findAll() {
        return repository.findAll();
    }

    public Set<String> getAllowedActions(Caso caso, Usuario user) {

        Map<String, Object> context = contextBuilder.build(caso, user);

        // Solo valido para la PoC. En uso real buscar un mecanismo mas performante.
        Set<String> acciones = repository.findDistinctAccionUsuarios();

        List<Rule> rules = repository.findAll();

        return ruleEngine.getAllowedActions(acciones, rules, context);
    }
}
