package com.fincatto.documentofiscal.transformers;

import com.fincatto.documentofiscal.classes.NFNotaInfoImpostoTributacaoIBSCBS;
import org.simpleframework.xml.transform.Transform;

public class NFNotaInfoImpostoTributacaoIBSCBSTransformer implements Transform<NFNotaInfoImpostoTributacaoIBSCBS> {

    @Override
    public NFNotaInfoImpostoTributacaoIBSCBS read(final String cstIbsCbs) {
        return NFNotaInfoImpostoTributacaoIBSCBS.valueOfCodigo(cstIbsCbs);
    }

    @Override
    public String write(final NFNotaInfoImpostoTributacaoIBSCBS cstIbsCbs) {
        return cstIbsCbs.getCodigo();
    }
}