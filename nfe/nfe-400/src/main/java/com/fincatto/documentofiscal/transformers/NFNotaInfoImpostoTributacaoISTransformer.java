package com.fincatto.documentofiscal.transformers;

import com.fincatto.documentofiscal.classes.NFNotaInfoImpostoTributacaoIS;
import org.simpleframework.xml.transform.Transform;

public class NFNotaInfoImpostoTributacaoISTransformer implements Transform<NFNotaInfoImpostoTributacaoIS> {

    @Override
    public NFNotaInfoImpostoTributacaoIS read(final String cstIs) {
        return NFNotaInfoImpostoTributacaoIS.valueOfCodigo(cstIs);
    }

    @Override
    public String write(final NFNotaInfoImpostoTributacaoIS cstIs) {
        return cstIs.getCodigo();
    }
}