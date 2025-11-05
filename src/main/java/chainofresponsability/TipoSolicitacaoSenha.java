package chainofresponsability;

public class TipoSolicitacaoSenha implements TipoSolicitacao {

    private static TipoSolicitacaoSenha tipoDocumentoDiploma = new TipoSolicitacaoSenha();

    private TipoSolicitacaoSenha() {};

    public static TipoSolicitacaoSenha getTipoDocumentoDiploma() {
        return tipoDocumentoDiploma;
    }
}
