package com.fincatto.documentofiscal.commons.assinatura;

import com.fincatto.documentofiscal.commons.CommonDFBase;
import org.simpleframework.xml.Attribute;

public class NFTransform extends CommonDFBase {
    private static final long serialVersionUID = -6622849156031856228L;

    @Attribute(name = "Algorithm", required = false)
    private String algorithm;

    public void setAlgorithm(final String algorithm) {
        this.algorithm = algorithm;
    }

    public String getAlgorithm() {
        return this.algorithm;
    }
}