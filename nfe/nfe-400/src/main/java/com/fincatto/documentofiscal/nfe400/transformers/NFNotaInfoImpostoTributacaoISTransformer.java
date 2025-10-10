package com.fincatto.documentofiscal.nfe400.transformers;

import com.fincatto.documentofiscal.nfe400.classes.NFNotaInfoImpostoTributacaoIS;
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