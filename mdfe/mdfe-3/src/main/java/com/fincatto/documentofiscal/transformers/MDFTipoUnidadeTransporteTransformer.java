package com.fincatto.documentofiscal.transformers;

import com.fincatto.documentofiscal.classes.def.MDFTipoUnidadeTransporte;
import org.simpleframework.xml.transform.Transform;

/**
 * Created by Eldevan Nery Junior on 06/11/17.
 */
public class MDFTipoUnidadeTransporteTransformer implements Transform<MDFTipoUnidadeTransporte> {

    @Override
    public MDFTipoUnidadeTransporte read(String value) {
        return MDFTipoUnidadeTransporte.valueOfCodigo(value);
    }

    @Override
    public String write(MDFTipoUnidadeTransporte value) {
        return value.getCodigo();
    }
}
