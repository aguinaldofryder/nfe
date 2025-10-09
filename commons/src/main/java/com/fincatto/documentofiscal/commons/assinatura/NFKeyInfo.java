package com.fincatto.documentofiscal.commons.assinatura;

import com.fincatto.documentofiscal.commons.CommonDFBase;
import org.simpleframework.xml.Element;

public class NFKeyInfo extends CommonDFBase {
    private static final long serialVersionUID = 7949034334524924221L;

    @Element(name = "X509Data", required = false)
    private NFX509Data data;

    public NFX509Data getData() {
        return this.data;
    }

    public void setData(final NFX509Data data) {
        this.data = data;
    }
}