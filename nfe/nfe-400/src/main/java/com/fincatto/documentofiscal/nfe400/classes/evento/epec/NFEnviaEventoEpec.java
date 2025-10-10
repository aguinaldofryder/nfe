package com.fincatto.documentofiscal.nfe400.classes.evento.epec;

import com.fincatto.documentofiscal.nfe400.DFBase;
import com.fincatto.documentofiscal.commons.validators.DFBigDecimalValidador;
import com.fincatto.documentofiscal.commons.validators.DFListValidador;
import com.fincatto.documentofiscal.commons.validators.DFStringValidador;
import org.simpleframework.xml.*;

import java.math.BigDecimal;
import java.util.List;

@Root(name = "envEvento")
@Namespace(reference = "http://www.portalfiscal.inf.br/nfe")
public class NFEnviaEventoEpec extends DFBase {

	@Attribute(name = "versao", required = true)
	private String versao;

	@Element(name = "idLote", required = true)
	private String idLote;

	@ElementList(entry = "evento", inline = true, required = true)
	private List<NFEventoEpec> evento;

	public void setVersao(final BigDecimal versao) {
		this.versao = DFBigDecimalValidador.tamanho5Com2CasasDecimais(versao, "Versao");
	}

	public String getVersao() {
		return this.versao;
	}

	public void setVersao(String versao) {
		this.versao = versao;
	}

	public String getIdLote() {
		return this.idLote;
	}

	public void setIdLote(final String idLote) {
		DFStringValidador.tamanho15N(idLote, "ID do Lote");
		this.idLote = idLote;
	}

	public List<NFEventoEpec> getEvento() {
		return this.evento;
	}

	public void setEvento(final List<NFEventoEpec> evento) {
		DFListValidador.tamanho20(evento, "Evento de Conting\u00eancia EPEC");
		this.evento = evento;
	}
}