package com.fincatto.documentofiscal.classes.distribuicao;

import com.fincatto.documentofiscal.DFBase;
import org.simpleframework.xml.Element;

public class MDFeDistribuicaoConsultaNSU extends DFBase {

	private static final long serialVersionUID = -582191692175285331L;

	@Element(name = "NSU")
	private String nsu;

	public String getNsu() {
		return this.nsu;
	}

	public MDFeDistribuicaoConsultaNSU setNsu(final String nsu) {
		this.nsu = nsu;
		return this;
	}

}
