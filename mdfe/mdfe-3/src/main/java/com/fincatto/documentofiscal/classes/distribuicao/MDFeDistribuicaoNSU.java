package com.fincatto.documentofiscal.classes.distribuicao;

import com.fincatto.documentofiscal.DFBase;
import org.simpleframework.xml.Element;

public class MDFeDistribuicaoNSU extends DFBase {
	private static final long serialVersionUID = -50569062199740836L;

	@Element(name = "ultNSU")
	private String ultimoNSU;

	public String getUltimoNSU() {
		return this.ultimoNSU;
	}

	public MDFeDistribuicaoNSU setUltimoNSU(final String ultimoNSU) {
		this.ultimoNSU = ultimoNSU;
		return this;
	}

}
