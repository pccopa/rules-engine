package ar.com.rulesengine.engine.repositories;

import ar.com.rulesengine.engine.entities.Rule;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Set;

public interface DecisionRuleRepository extends JpaRepository <Rule, Long> {

    // solo para la PoC.. reemplazar en uso real
    @Query("SELECT DISTINCT r.action FROM Rule r")
    Set<String> findDistinctAccionUsuarios();

}
