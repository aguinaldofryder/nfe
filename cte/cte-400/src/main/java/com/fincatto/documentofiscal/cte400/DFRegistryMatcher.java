package com.fincatto.documentofiscal.cte400;

import com.fincatto.documentofiscal.commons.CommonDFRegistryMatcher;
import com.fincatto.documentofiscal.cte400.classes.*;
import com.fincatto.documentofiscal.cte400.transformers.*;

public class DFRegistryMatcher extends CommonDFRegistryMatcher {

    public DFRegistryMatcher() {

        // CTe 4.00
        super.bind(CTTipoEmissao.class, new CTTipoEmissaoTransformer());
        super.bind(CTFinalidade.class, new CTFinalidadeTransformes());
        super.bind(CTProcessoEmissao.class, new CTProcessoEmissaoTransformer());
        super.bind(CTModal.class, new CTModalTransformer());
        super.bind(CTTipoServico.class, new CTTipoServicoTransformer());
        super.bind(CTRetirada.class, new CTRetiradaTransformer());
        super.bind(CTIndicadorTomador.class, new CTIndicadorTomadorTransformer());
        super.bind(CTTipoImpressao.class, new CTTipoImpressaoTransformes());
        super.bind(CTTomadorServico.class, new CTTomadorServicoTransformer());
        super.bind(CTTipoPrazoDataEntrega.class, new CTTipoPrazoDataEntregaTransformer());
        super.bind(CTTipoPrazoHoraEntrega.class, new CTTipoPrazoHoraEntregaTransformer());
        super.bind(CTUnidadeMedida.class, new CTUnidadeMedidaTransformer());
        super.bind(CTModeloNF.class, new CTModeloNFTransformer());
        super.bind(CTTipoUnidadeCarga.class, new CTTipoUnidadeCargaTransformer());
        super.bind(CTTipoUnidadeTransporte.class, new CTTipoUnidadeTransporteTransformer());
        super.bind(CTTipoDocumento.class, new CTTipoDocumentoTransformer());
        super.bind(CTTipoDocumentoTransporteAnterior.class, new CTTipoDocumentoTransporteAnteriorTransformer());
        super.bind(CTCodigoSituacaoTributariaICMS.class, new CTCodigoSituacaoTributariaICMSTransformer());
        super.bind(CTInformacoesManuseio.class, new CTInformacoesManuseioTransformer());
        super.bind(CTClasseTarifa.class, new CTClasseTarifaTransformer());
        super.bind(CTUnidadeMedidaProdPerigosos.class, new CTUnidadeMedidaProdPerigososTransformer());
        super.bind(CTTipoDirecao.class, new CTTipoDirecaoTransformer());
        super.bind(CTTipoTrafego.class, new CTTipoTrafegoTransformer());
        super.bind(CTTipoFerrovia.class, new CTTipoFerroviaTransformer());
        super.bind(CTIndicadoNegociavel.class, new CTIndicadoNegociavelTransformer());
        super.bind(CTTipoRegimeTributario.class, new CTTipoRegimeTributarioTransformer());
        super.bind(CTTipoEspecieGtv.class, new CTTipoEspecieGtvTransformer());
        super.bind(CTMotivoInsucesso.class, new CTMotivoInsucessoTransformer());
        super.bind(CTResponsavelSeguro.class, new CTResponsavelSeguroTransformer());
        super.bind(CTTipoFretamento.class, new CTTipoFretamentoTransformer());
        super.bind(CTTipoProprietario.class, new CTTipoProprietarioTransformer());
        super.bind(CTTipoServicoOS.class, new CTTipoServicoOSTransformer());
        super.bind(CTipoComponenteGTVe.class, new CTipoComponenteGTVeTransformer());
    }
}