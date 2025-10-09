package com.fincatto.documentofiscal.transformers;

import com.fincatto.documentofiscal.classes.def.MDFTipoIndAltoDesempenho;
import org.simpleframework.xml.transform.Transform;

/**
 * Created by Edivaldo Ramos on 07/10/25.
 */
public class MDFTipoIndAltoDesempenhoTransformer implements Transform<MDFTipoIndAltoDesempenho> {

    @Override
    public MDFTipoIndAltoDesempenho read(String value) {
        return MDFTipoIndAltoDesempenho.valueOfCodigo(value);
    }

    @Override
    public String write(MDFTipoIndAltoDesempenho value) {
        return value.getCodigo();
    }
}
