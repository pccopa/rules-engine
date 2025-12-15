package ar.com.rulesengine.engine.model;

import ar.com.rulesengine.pdc.LoggedUser;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class RuleContext {

    private Object caso;
    private LoggedUser loggedUser;
    private Object infoAdicional;
}
