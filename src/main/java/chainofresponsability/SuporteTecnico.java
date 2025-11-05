package chainofresponsability;

public class SuporteTecnico extends Suporte {
    
    public SuporteTecnico(Suporte superior) {
        listaDocumentos.add(TipoSolicitacaoRede.getTipoDocumentoMatricula());
        setFuncionarioSuperior(superior);
    }
    
    public String getDescricaoCargo() {
        return "Tecnico";
    }
}
