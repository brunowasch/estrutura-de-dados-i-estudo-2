package listas.simplesmenteEncadeada.ex3;

public class ListaSimplesmenteEncadeada {
    private Nodo cabeca;

    
    public ListaSimplesmenteEncadeada(Nodo cabeca) {
        this.cabeca = cabeca;
    }

    public Nodo getCabeca() {
        return cabeca;
    }


    public void setCabeca(Nodo cabeca) {
        this.cabeca = cabeca;
    }

    public boolean removerSegundoElemento() {
       if (this.getCabeca() == null || this.getCabeca().getProximo() == null)
            return false;

        Nodo segundoElemento = this.getCabeca().getProximo();
        this.getCabeca().setProximo(segundoElemento.getProximo());
        return true;
    }
}
