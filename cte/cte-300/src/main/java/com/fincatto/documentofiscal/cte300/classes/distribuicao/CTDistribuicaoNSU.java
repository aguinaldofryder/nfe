package com.fincatto.documentofiscal.cte300.classes.distribuicao;

import com.fincatto.documentofiscal.cte300.DFBase;
import org.simpleframework.xml.Element;

public class CTDistribuicaoNSU extends DFBase {
    private static final long serialVersionUID = -50569062199740836L;

    @Element(name = "ultNSU")
    private String ultimoNSU;

    public String getUltimoNSU() {
        return this.ultimoNSU;
    }

    public CTDistribuicaoNSU setUltimoNSU(final String ultimoNSU) {
        this.ultimoNSU = ultimoNSU;
        return this;
    }

}
