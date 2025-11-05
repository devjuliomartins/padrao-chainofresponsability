package chainofresponsability;

public class SuporteGerente extends Suporte {

    public SuporteGerente(Suporte superior) {
        listaDocumentos.add(TipoSolicitacaoSenha.getTipoDocumentoDiploma());
        setFuncionarioSuperior(superior);
    }
    
    public String getDescricaoCargo() {
        return "Gerente";
    }

}
