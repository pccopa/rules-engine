package ar.com.rulesengine.engine.entities;

import ar.com.rulesengine.engine.enums.RuleEffect;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Entity
@Data
public class Rule {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String action;

    @Enumerated(EnumType.STRING)
    private RuleEffect effect;

    // Cuando el rol es null la regla aplica a todos los roles
    private String role;

    // Cuando el canal es null la regla aplica a todos
    private String channel;

    @OneToMany(mappedBy = "rule", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
    private List<RuleGroup> ruleGroups = new ArrayList<>();
}
