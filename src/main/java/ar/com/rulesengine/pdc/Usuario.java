package ar.com.rulesengine.pdc;

import lombok.Data;

import java.util.List;

@Data
public class Usuario {
    private String codigo;
    private String tipo;
    private List<String> roles;
}
