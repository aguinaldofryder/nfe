package com.fincatto.documentofiscal.nfe310.webservices.statusservico.consulta;

import com.fincatto.documentofiscal.nfe310.webservices.statusservico.consulta.NfeStatusServico2Stub.NfeStatusServicoNF2Result;

abstract class NfeStatusServico2CallbackHandler {

    protected final Object clientData;
	
	public NfeStatusServico2CallbackHandler(final Object clientData) {
		this.clientData = clientData;
	}
	
	public NfeStatusServico2CallbackHandler() {
		this.clientData = null;
	}
	
	public Object getClientData() {
		return this.clientData;
	}
	
	public void receiveResultnfeStatusServicoNF2(final NfeStatusServicoNF2Result result) {
	}
	
	public void receiveErrornfeStatusServicoNF2(final Exception e) {
	}
}