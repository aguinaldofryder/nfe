package com.fincatto.documentofiscal.nfe310.classes.distribuicao;

import com.fincatto.documentofiscal.nfe310.DFBase;
import org.simpleframework.xml.Element;

public class NFDistribuicaoNSU extends DFBase {
    private static final long serialVersionUID = -7160177161852010611L;

    @Element(name = "ultNSU")
    private String ultimoNSU;

    public String getUltimoNSU() {
        return this.ultimoNSU;
    }

    public NFDistribuicaoNSU setUltimoNSU(final String ultimoNSU) {
        this.ultimoNSU = ultimoNSU;
        return this;
    }

}
