package listas.simplesmenteEncadeada.ex2;

public class ListaSimplesmenteEncadeada {
    public Nodo cabeca;
    private int contador;

    public ListaSimplesmenteEncadeada() {
        this.cabeca = null;
        this.contador = 0;
    }

    public Nodo getCabeca() {
        return cabeca;
    }

    public void setCabeca(Nodo cabeca) {
        this.cabeca = cabeca;
    }

    public int getContador() {
        return contador;
    }

    public void setContador(int contador) {
        this.contador = contador;
    }

    public void adicionarCabeca(int valor, String nome) {
        Nodo cabeca = new Nodo(valor, nome);
        if (this.getCabeca() == null) {
            this.setCabeca(cabeca);
            this.setContador(this.getContador() + 1);
        } else {
            cabeca.setProximo(this.getCabeca());
            this.setCabeca(cabeca);
            this.setContador(this.getContador() + 1);
        }
    }

    public void adicionarNodo(int valor, String nome) {
        if (this.getCabeca() != null) {
            Nodo nodo = new Nodo(valor, nome);
            Nodo nodoAux = this.getCabeca();
            while (nodoAux.getProximo() != null) 
                nodoAux = nodoAux.getProximo();
            nodoAux.setProximo(nodo);
            this.setContador(this.getContador() + 1);
        } else 
            adicionarCabeca(valor, nome);
    }

    public void adicionarNodoNaPosicao(int n, int valor, String nome) {
        if (n > this.getContador() || n < 0) {
            System.out.println("Valor de N inválido.");
            return;
        }
        if (n == 0) {
            adicionarCabeca(valor, nome);
            return;
        }
        
        Nodo nodo = new Nodo(valor, nome);
        Nodo nodoAux = this.getCabeca();
        Nodo nodoAuxAnterior = null;
        int i = 0;
        while (i < n) {
            nodoAuxAnterior = nodoAux;
            nodoAux = nodoAux.getProximo(); 
            i++;
        }
        
        nodoAuxAnterior.setProximo(nodo);
        nodo.setProximo(nodoAux);
        this.setContador(this.getContador() + 1);
    }

    public void removerNodoNaPosicao(int n) {
        if (listaVazia() || n > this.getContador() || n < 0) {
            System.out.println("Valor de N inválido.");
            return;
        }

        if (n == 0) {
            this.setCabeca(this.getCabeca().getProximo()); 
            this.setContador(this.getContador() - 1);
            return;
        }
              
        
        Nodo nodoAux = this.getCabeca();
        Nodo nodoAuxAnterior = null;
        int i = 0;
        while (i < n) {
            nodoAuxAnterior = nodoAux;
            nodoAux = nodoAux.getProximo();
            i++;
        }
        nodoAuxAnterior.setProximo(nodoAux.getProximo());
        this.setContador(this.getContador() - 1);
    }

    public void imprimirLista() {
        Nodo nodoAux = this.getCabeca();
        while (nodoAux != null) {
            if (nodoAux.getProximo() == null)
                System.out.print("Valor: " + nodoAux.getValor() + " | Nome: " + nodoAux.getNome());
            else
                System.out.print("Valor: " + nodoAux.getValor() + " | Nome: " + nodoAux.getNome() + " -> ");
            nodoAux = nodoAux.getProximo();
        }
        System.out.println();
    }

    public boolean listaVazia() {
        return this.getContador() == 0;
    }
}
