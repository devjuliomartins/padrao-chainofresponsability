package chainofresponsability;

import java.util.ArrayList;

public abstract class Suporte {

    protected ArrayList listaDocumentos = new ArrayList();
    private Suporte suporteSuperior;

    public Suporte getFuncionarioSuperior() {
        return suporteSuperior;
    }

    public void setFuncionarioSuperior(Suporte suporteSuperior) {
        this.suporteSuperior = suporteSuperior;
    }
    
    public abstract String getDescricaoCargo();
    
    public String assinarDocumento(Solicitacao solicitacao) {
        if (listaDocumentos.contains(solicitacao.getTipoDocumento())) {
            return getDescricaoCargo();
        }
        else {
            if (suporteSuperior != null) {
                return suporteSuperior.assinarDocumento(solicitacao);
            }
            else 
            {
                return "Sem assinatura";
            }
        }        
    }
}
