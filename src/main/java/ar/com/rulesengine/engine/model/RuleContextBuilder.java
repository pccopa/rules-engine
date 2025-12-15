package ar.com.rulesengine.engine.model;

import ar.com.rulesengine.engine.core.ContextFlattener;
import ar.com.rulesengine.pdc.Caso;
import ar.com.rulesengine.pdc.LoggedUser;
import ar.com.rulesengine.pdc.Usuario;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
@RequiredArgsConstructor
public class RuleContextBuilder {

    private final ObjectMapper objectMapper;

    public Map<String, Object> build(Caso caso, Usuario usuario) {
        return build(caso, usuario, null);
    }

    public Map<String, Object> build(Caso caso, Usuario usuario, Object infoAdicional) {

        // Solo en PoC.. Ver aplicacion real
        LoggedUser userCtx = LoggedUser.builder()
                .usuario(usuario.getCodigo())
                .tipo_usuario(usuario.getTipo())
                .roles(usuario.getRoles())
                .build();

        RuleContext ctx = RuleContext.builder()
                .caso(caso)
                .loggedUser(userCtx)
                .infoAdicional(infoAdicional)
                .build();

        return ContextFlattener.flatten(ctx, "", objectMapper);
    }
}

