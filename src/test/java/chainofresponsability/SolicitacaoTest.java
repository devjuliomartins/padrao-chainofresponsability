package chainofresponsability;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SolicitacaoTest {

    SuporteGerente gerente;
    SuporteSupervisor supervisor;
    SuporteTecnico tecnico;
    SuporteAtendente atendente;

    @BeforeEach
    void setUp() {
        gerente = new SuporteGerente(null);
        supervisor = new SuporteSupervisor(gerente);
        tecnico = new SuporteTecnico(supervisor);
        atendente = new SuporteAtendente(tecnico);
    }

    @Test
    void deveRetornarAtendenteParaAssinaturaHistorico() {
        assertEquals("Atendente", atendente.assinarDocumento(new Solicitacao(TipoSolicitacaoSistema.getTipoDocumentoHistorico())));
    }

    @Test
    void deveRetornarTecnicoParaAssinaturaMatricula() {
        assertEquals("Tecnico", atendente.assinarDocumento(new Solicitacao(TipoSolicitacaoRede.getTipoDocumentoMatricula())));
    }

    @Test
    void deveRetornarSupervisorParaAssinaturaCertificado() {
        assertEquals("Supervisor", atendente.assinarDocumento(new Solicitacao(TipoSolicitacaoHardware.getTipoDocumentoCertificado())));
    }

    @Test
    void deveRetornarGerenteParaAssinaturaDiploma() {
        assertEquals("Gerente", atendente.assinarDocumento(new Solicitacao(TipoSolicitacaoSenha.getTipoDocumentoDiploma())));
    }

    @Test
    void deveRetornarSemAssinaturaParaAssinaturaBoleto() {
        assertEquals("Sem assinatura", atendente.assinarDocumento(new Solicitacao(TipoSolicitacaoBackup.getTipoDocumentoBoleto())));
    }

}