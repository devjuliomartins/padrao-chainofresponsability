package chainofresponsability;

public class TipoSolicitacaoHardware implements TipoSolicitacao {

    private static TipoSolicitacaoHardware tipoDocumentoCertificado = new TipoSolicitacaoHardware();

    private TipoSolicitacaoHardware() {};

    public static TipoSolicitacaoHardware getTipoDocumentoCertificado() {
        return tipoDocumentoCertificado;
    }
}
