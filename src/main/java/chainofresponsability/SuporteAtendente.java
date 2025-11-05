package chainofresponsability;

public class SuporteAtendente extends Suporte {
    
    public SuporteAtendente(Suporte superior) {
        listaDocumentos.add(TipoSolicitacaoSistema.getTipoDocumentoHistorico());
        setFuncionarioSuperior(superior);
    }
    
    public String getDescricaoCargo() {
        return "Atendente";
    }

}
