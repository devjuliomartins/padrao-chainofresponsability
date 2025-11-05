package chainofresponsability;

public class TipoSolicitacaoBackup implements TipoSolicitacao {

    private static TipoSolicitacaoBackup tipoDocumentoBoleto = new TipoSolicitacaoBackup();

    private TipoSolicitacaoBackup() {};
    
    public static TipoSolicitacaoBackup getTipoDocumentoBoleto() {
        return tipoDocumentoBoleto;
    }
}
