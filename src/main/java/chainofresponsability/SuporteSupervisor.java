package chainofresponsability;

public class SuporteSupervisor extends Suporte {

    public SuporteSupervisor(Suporte superior) {
        listaDocumentos.add(TipoSolicitacaoHardware.getTipoDocumentoCertificado());
        setFuncionarioSuperior(superior);
    }
    
    public String getDescricaoCargo() {
        return "Supervisor";
    }

}
