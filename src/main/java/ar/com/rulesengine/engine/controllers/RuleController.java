package ar.com.rulesengine.engine.controllers;

import ar.com.rulesengine.engine.entities.Rule;
import ar.com.rulesengine.engine.services.RuleService;
import ar.com.rulesengine.pdc.Caso;
import ar.com.rulesengine.pdc.Usuario;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Set;

@RestController
@RequestMapping("/rules")
@RequiredArgsConstructor
public class RuleController {

    private final RuleService ruleService;

    @GetMapping
    public List<Rule> findAll() {
        return ruleService.findAll();
    }

    @GetMapping("/allowed/{casoId}")
    public Set<String> allowedActions (@PathVariable Long casoId) {
        // Solo para la PoC.. usar el casoId
        Caso caso = new Caso();
        Usuario usuario = new Usuario();
        return ruleService.getAllowedActions(caso, usuario);
    }

}
