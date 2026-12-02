package listas.simplesmenteEncadeada.ex2;

public class Nodo {
    private int valor;
    private String nome;
    private Nodo proximo;

    public Nodo(int valor, String nome) {
        this.valor = valor;
        this.nome = nome;
        this.proximo = null;
    }

    public int getValor() {
        return valor;
    }

    public void setValor(int valor) {
        this.valor = valor;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Nodo getProximo() {
        return proximo;
    }

    public void setProximo(Nodo proximo) {
        this.proximo = proximo;
    }
}