package com.fincatto.documentofiscal.classes.distribuicao;

import com.fincatto.documentofiscal.DFBase;
import org.simpleframework.xml.ElementList;

import java.util.List;

public class MDFeDistribuicaoDFeLote extends DFBase {
	private static final long serialVersionUID = 5213446895183202408L;

	@ElementList(name = "docZip", inline = true, required = false)
	private List<MDFeDistribuicaoDocumentoZip> docZip;

	public List<MDFeDistribuicaoDocumentoZip> getDocZip() {
		return this.docZip;
	}

	public MDFeDistribuicaoDFeLote setDocZip(final List<MDFeDistribuicaoDocumentoZip> docZip) {
		this.docZip = docZip;
		return this;
	}
}