package com.fincatto.documentofiscal.commons.assinatura;

import com.fincatto.documentofiscal.commons.CommonDFBase;
import org.simpleframework.xml.Element;

public class NFX509Data extends CommonDFBase {
    private static final long serialVersionUID = -6830481116538046654L;

    @Element(name = "X509Certificate", required = false)
    private String x509certificate;

    public String getX509certificate() {
        return this.x509certificate;
    }

    public void setX509certificate(final String x509certificate) {
        this.x509certificate = x509certificate;
    }
}