package ar.com.rulesengine.engine.entities;

import ar.com.rulesengine.engine.enums.OperatorRule;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import lombok.Data;

@Entity
@Data
public class RuleCondition {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JsonIgnore
    private RuleGroup ruleGroup;

    // En objetos complejos la anidacion es separada por .
    private String attribute;

    @Enumerated(EnumType.STRING)
    private OperatorRule operator;

    // El valor de la comparacion. Puede ser un dato concreto o apuntar a un atributo particular del ctx
    private String compareValue;
}
