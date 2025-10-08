package com.fincatto.documentofiscal.transformers;

import com.fincatto.documentofiscal.classes.NFNotaSituacaoOperacionalSimplesNacional;
import org.simpleframework.xml.transform.Transform;

public class NFNotaSituacaoOperacionalSimplesNacionalTransformer implements Transform<NFNotaSituacaoOperacionalSimplesNacional> {

    @Override
    public NFNotaSituacaoOperacionalSimplesNacional read(final String codigo) {
        return NFNotaSituacaoOperacionalSimplesNacional.valueOfCodigo(codigo);
    }

    @Override
    public String write(final NFNotaSituacaoOperacionalSimplesNacional situacaoOperacional) {
        return situacaoOperacional.getCodigo();
    }
}