package chainofresponsability;

public class TipoSolicitacaoSistema implements TipoSolicitacao {

    private static TipoSolicitacaoSistema tipoDocumentoHistorico = new TipoSolicitacaoSistema();

    private TipoSolicitacaoSistema() {};
    
    public static TipoSolicitacaoSistema getTipoDocumentoHistorico() {
        return tipoDocumentoHistorico;
    }

}
