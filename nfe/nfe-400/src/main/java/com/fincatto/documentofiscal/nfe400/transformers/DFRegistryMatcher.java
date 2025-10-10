package com.fincatto.documentofiscal.nfe400.transformers;


import com.fincatto.documentofiscal.classes.*;
import com.fincatto.documentofiscal.nfe400.classes.*;
import com.fincatto.documentofiscal.nfe400.classes.nota.*;
import com.fincatto.nfe400.classes.*;
import com.fincatto.documentofiscal.nfe400.classes.cadastro.NFIndicadorContribuinteCTe;
import com.fincatto.documentofiscal.nfe400.classes.cadastro.NFIndicadorContribuinteNFe;
import com.fincatto.documentofiscal.nfe400.classes.cadastro.NFSituacaoContribuinte;
import com.fincatto.documentofiscal.nfe400.classes.lote.envio.NFLoteIndicadorProcessamento;
import com.fincatto.documentofiscal.classes.nota.*;
import com.fincatto.documentofiscal.commons.DFAmbiente;
import com.fincatto.documentofiscal.commons.DFModelo;
import com.fincatto.documentofiscal.commons.DFPais;
import com.fincatto.documentofiscal.commons.DFUnidadeFederativa;
import com.fincatto.documentofiscal.commons.transformers.*;
import com.fincatto.documentofiscal.nfe.shared.NFTipoEmissao;
import com.fincatto.documentofiscal.nfe.shared.transformers.NFTipoEmissaoTransformer;
import com.fincatto.nfe400.classes.nota.*;
import org.simpleframework.xml.transform.RegistryMatcher;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZonedDateTime;

public class DFRegistryMatcher extends RegistryMatcher {

    public DFRegistryMatcher() {
        super.bind(DFModelo.class, new DFModeloTransformer());
        super.bind(DFAmbiente.class, new DFAmbienteTransformer());
        super.bind(LocalDate.class, new DFLocalDateTransformer());
        super.bind(LocalTime.class, new DFLocalTimeTransformer());
        super.bind(ZonedDateTime.class, new DFDateTimeTransformer());
        super.bind(LocalDateTime.class, new DFLocalDateTimeTransformer());
        super.bind(ZonedDateTime.class, new DFZonedDateTimeTransformer());
        super.bind(DFUnidadeFederativa.class, new DFUnidadeFederativaTransformer());
        super.bind(NFTipoEmissao.class, new NFTipoEmissaoTransformer());
        super.bind(DFPais.class, new DFPaisTransformer());

        // NFE 4.00
        super.bind(NFTipo.class, new NFTipoTransformer());
        super.bind(NFTipoDeducaoIcms.class, new NFTipoDeducaoIcmsTransformer());
        super.bind(NFOrigem.class, new NFOrigemTransformer());
        super.bind(NFSituacao.class, new NFSituacaoTransformer());
        super.bind(NFFinalidade.class, new NFFinalidadeTransformer());
        super.bind(NFTipoImpressao.class, new NFTipoImpressaoTransformer());
        super.bind(NFOrigemProcesso.class, new NFOrigemProcessoTransformer());
        super.bind(NFOperadoraCartao.class, new NFOperadoraCartaoTransformer());
        super.bind(NFProcessoEmissor.class, new NFProgramaEmissorTransformer());
        super.bind(NFModalidadeFrete.class, new NFModalidadeFreteTransformer());
        super.bind(NFRegimeTributario.class, new NFRegimeTributarioTransformer());
        super.bind(NFNotaInfoVeiculoCor.class, new NFNotaInfoVeiculoCorTransformer());
        super.bind(NFMeioPagamento.class, new NFMeioPagamentoTransformer());
        super.bind(NFIndicadorFormaPagamento.class, new NFIndicadorFormaPagamentoTransformer());
        super.bind(NFNotaInfoTipoVeiculo.class, new NFNotaInfoTipoVeiculoTransformer());
        super.bind(NFSituacaoContribuinte.class, new NFSituacaoContribuinteTransformer());
        super.bind(NFNotaInfoEspecieVeiculo.class, new NFNotaInfoEspecieVeiculoTransformer());
        super.bind(NFProdutoCompoeValorNota.class, new NFProdutoCompoeValorNotaTransformer());
        super.bind(NFTipoIntegracaoPagamento.class, new NFTipoIntegracaoPagamentoTransformer());
        super.bind(NFIndicadorIEDestinatario.class, new NFIndicadorIEDestinatarioTransformer());
        super.bind(NFOperacaoConsumidorFinal.class, new NFOperacaoConsumidorFinalTransformer());
        super.bind(NFNotaInfoCombustivelTipo.class, new NFNotaInfoCombustivelTipoTransformer());
        super.bind(NFIndicadorContribuinteCTe.class, new NFIndicadorContribuinteCTTransformer());
        super.bind(NFIndicadorContribuinteNFe.class, new NFIndicadorContribuinteNFeTransformer());
        super.bind(NFNotaMotivoDesoneracaoICMS.class, new NFNotaMotivoDesoneracaoICMSTransformer());
        super.bind(NFLoteIndicadorProcessamento.class, new NFLoteIndicadorProcessamentoTransformer());
        super.bind(NFViaTransporteInternacional.class, new NFViaTransporteInternacionalTransformer());
        super.bind(NFIndicadorPresencaComprador.class, new NFIndicadorPresencaCompradorTransformer());
        super.bind(NFFormaImportacaoIntermediacao.class, new NFFormaImportacaoIntermediacaoTransformer());
        super.bind(NFIndicadorEscalaRelevante.class, new NFIndicadorEscalaRelevanteTransformer());
        super.bind(NFNotaInfoImpostoTributacaoICMS.class, new NFNotaInfoImpostoTributacaoICMSTransformer());
        super.bind(NFNotaInfoSituacaoTributariaIPI.class, new NFNotaInfoSituacaoTributariaIPITransformer());
        super.bind(NFNotaInfoSituacaoTributariaPIS.class, new NFNotaInfoSituacaoTributariaPISTransformer());
        super.bind(NFNotaInfoItemModalidadeBCICMSST.class, new NFnotaInfoItemModalidadeBCICMSSTTransformer());
        super.bind(NFNotaInfoRegimeEspecialTributacao.class, new NFNotaInfoRegimeEspecialTributacaoTransformer());
        super.bind(NFNotaInfoSituacaoTributariaCOFINS.class, new NFNotaInfoSituacaoTributariaCOFINSTransformer());
        super.bind(NFNotaInfoItemProdutoArmamentoTipo.class, new NFNotaInfoItemProdutoArmamentoTipoTransformer());
        super.bind(NFIdentificadorLocalDestinoOperacao.class, new NFIdentificadorLocalDestinoOperacaoTransformer());
        super.bind(NFNotaInfoItemProdutoVeiculoCondicao.class, new NFNotaInfoItemProdutoVeiculoCondicaoTransformer());
        super.bind(NFNotaInfoItemProdutoVeiculoRestricao.class, new NFNotaInfoItemProdutoVeiculoRestricaoTransformer());
        super.bind(NFNotaInfoItemIndicadorIncentivoFiscal.class, new NFNotaInfoItemIndicadorIncentivoFiscalTransformer());
        super.bind(NFNotaInfoItemIndicadorExigibilidadeISS.class, new NFNotaInfoItemIndicadorExigibilidadeISSTransformer());
        super.bind(NFNotaSituacaoOperacionalSimplesNacional.class, new NFNotaSituacaoOperacionalSimplesNacionalTransformer());
        super.bind(NFNotaInfoItemProdutoVeiculoTipoOperacao.class, new NFNotaInfoItemProdutoVeiculoTipoOperacaoTransformer());
        super.bind(NFNotaInfoItemProdutoVeiculoCondicaoChassi.class, new NFNotaInfoItemProdutoVeiculoCondicaoChassiTransformer());
        super.bind(NFNotaInfoItemModalidadeBCICMS.class, new NFNotaInfoItemModalidadeBCICMSTransformer());
        super.bind(NFIndicadorIntermediador.class, new NFIndicadorIntermediadorTransformer());
        super.bind(NFTipoAtoConcessorio.class, new NFTipoAtoConcessorioTransformer());
        super.bind(NFIndicadorSomaCofinsST.class, new NFIndicadorSomaCofinsSTTransformer());
        super.bind(NFIndicadorSomaPISST.class, new NFIndicadorSomaPISSTTransformer());
        super.bind(NFNotaMotivoReducaoADREM.class, new NFNotaMotivoReducaoADREMTransformer());
        super.bind(NFIndicadorImportacao.class, new NFIndicadorImportacaoTransformer());
        super.bind(NFNotaInfoAgropecuarioTipoGuia.class, new NFNotaInfoAgropecuarioTipoGuiaTransformer());

        // Reforma tributaria
        super.bind(NFNotaInfoImpostoTributacaoIS.class, new NFNotaInfoImpostoTributacaoISTransformer());
        super.bind(NFNotaInfoImpostoTributacaoIBSCBS.class, new NFNotaInfoImpostoTributacaoIBSCBSTransformer());
    }
}