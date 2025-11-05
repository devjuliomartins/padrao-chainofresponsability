package chainofresponsability;

public class Solicitacao {

    private TipoSolicitacao tipoSolicitacao;

    public Solicitacao(TipoSolicitacao tipoSolicitacao) {
        this.tipoSolicitacao = tipoSolicitacao;
    }
    
    public TipoSolicitacao getTipoDocumento() {
        return tipoSolicitacao;
    }

    public void setTipoDocumento(TipoSolicitacao tipoSolicitacao) {
        this.tipoSolicitacao = tipoSolicitacao;
    }
    
}
