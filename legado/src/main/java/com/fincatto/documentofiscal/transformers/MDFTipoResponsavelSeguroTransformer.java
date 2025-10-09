package com.fincatto.documentofiscal.transformers;

import com.fincatto.documentofiscal.classes.def.MDFTipoResponsavelSeguro;
import org.simpleframework.xml.transform.Transform;

/**
 * Created by Eldevan Nery Junior on 07/12/17.
 */
public class MDFTipoResponsavelSeguroTransformer implements Transform<MDFTipoResponsavelSeguro> {

    @Override
    public MDFTipoResponsavelSeguro read(String value) {
        return MDFTipoResponsavelSeguro.valueOfCodigo(value);
    }

    @Override
    public String write(MDFTipoResponsavelSeguro value) {
        return value.getCodigo();
    }
}
