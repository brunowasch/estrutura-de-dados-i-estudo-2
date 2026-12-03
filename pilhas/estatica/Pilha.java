package pilhas.estatica;

public class Pilha {
    private int topo;
    private Aviao aviao[];

    public Pilha(int tamanho) {
        this.topo = 0;
        this.aviao = new Aviao[tamanho];
    }

    public int getTopo() {
        return topo;
    }

    public void setTopo(int topo) {
        this.topo = topo;
    }

    public Aviao[] getAviao() {
        return aviao;
    }

    public void setAviao(Aviao[] aviao) {
        this.aviao = aviao;
    }

    public boolean push(String companhia, String prefixo) {
        if (getTopo() < this.aviao.length) {
            Aviao criarAviao = new Aviao(companhia, prefixo);
            this.aviao[getTopo()] = criarAviao;
            setTopo(topo+1);
            return true;
        }
        return false;
    }

    public boolean pilhaVazia() {
        return this.getTopo() == 0;
    }

    public Aviao pop() {
        if (!pilhaVazia()) {
            Aviao aviaoTopo = aviao[this.getTopo() - 1];
            setTopo(this.topo-1);
            return aviaoTopo;
        }
        return null;
    }

    public Aviao peek() {
        if (this.getTopo() > 0)
            return this.aviao[getTopo() - 1];
        return null;
    }

    public void imprimirPilha() {
        if (!pilhaVazia()) {
            for (int i = getTopo() - 1; i >= 0; i--) {
                if (i == 0)
                    System.out.print("Companhia: " + this.aviao[i].getCompanhia() + " | Prefixo: " + this.aviao[i].getPrefixo());
                else
                    System.out.print("Companhia: " + this.aviao[i].getCompanhia() + " | Prefixo: " + this.aviao[i].getPrefixo() + " -> ");
            }
            System.out.println();
        }  
    }
}
