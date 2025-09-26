package com.fincatto.documentofiscal.nfe.shared.transformers;


import com.fincatto.documentofiscal.nfe.shared.NFTipoEmissao;
import org.simpleframework.xml.transform.Transform;


public class NFTipoEmissaoTransformer implements Transform<NFTipoEmissao> {

    @Override
    public NFTipoEmissao read(final String codigo) {
        return NFTipoEmissao.valueOfCodigo(codigo);
    }

    @Override
    public String write(final NFTipoEmissao tipo) {
        return tipo.getCodigo();
    }
}