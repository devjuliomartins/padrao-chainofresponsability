package chainofresponsability;

public class TipoSolicitacaoRede implements TipoSolicitacao {

    private static TipoSolicitacaoRede tipoDocumentoMatricula = new TipoSolicitacaoRede();

    private TipoSolicitacaoRede() {};
    
    public static TipoSolicitacaoRede getTipoDocumentoMatricula() {
        return tipoDocumentoMatricula;
    }

}
