package ar.com.rulesengine.pdc;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class LoggedUser {
    private String codigo;
    private String usuario;
    private String tipo_usuario;
    private List<String> roles;
}
