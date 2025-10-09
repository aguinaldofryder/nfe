package com.fincatto.documentofiscal;

import com.fincatto.documentofiscal.commons.DFUnidadeFederativa;
import com.fincatto.documentofiscal.classes.def.MDFTipoEmissao;
import org.junit.Assert;
import org.junit.Test;
import org.simpleframework.xml.core.Persister;

import java.security.KeyStore;

public class MDFeConfigTest {

    @Test
    public void testaParametrosPadrao() {
        final MDFeConfigTeste config = new MDFeConfigTeste();
        Assert.assertEquals("3.00", MDFeConfig.VERSAO);
        Assert.assertEquals("http://www.portalfiscal.inf.br/mdfe", MDFeConfig.NAMESPACE);
        Assert.assertEquals(MDFTipoEmissao.NORMAL, config.getTipoEmissao());
    }

    public class MDFeConfigTeste extends MDFeConfig {

        @Override
        public DFUnidadeFederativa getCUF() {
            return null;
        }

        @Override
        public KeyStore getCertificadoKeyStore() {
            return null;
        }

        @Override
        public String getCertificadoSenha() {
            return null;
        }

        @Override
        public KeyStore getCadeiaCertificadosKeyStore() {
            return null;
        }

        @Override
        public String getCadeiaCertificadosSenha() {
            return null;
        }

        @Override
        public Persister getPersister() {
            return new DFPersister();
        }
    }
}
