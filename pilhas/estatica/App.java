package pilhas.estatica;

import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Pilha de aviões!");
        int opc;
        int tamanho;
        do {
            System.out.print("Tamanho da pilha: ");
            tamanho = scanner.nextInt();
        } while(tamanho <= 0);
        Pilha pilha = new Pilha(tamanho);
        do {
            System.out.println("Selecione uma opção:");
            System.out.println("1 - Empilhar avião");
            System.out.println("2 - Decolar avião do topo");
            System.out.println("3 - Imprimir pilha");
            System.out.println("0 - Sair");
            opc = scanner.nextInt();
            switch (opc) {
                case 1:
                    scanner = new Scanner(System.in);
                    System.out.print("Companhia: ");
                    String companhia = scanner.nextLine();
                    System.out.print("Prefixo: ");
                    String prefixo = scanner.nextLine();
                    if (!pilha.push(companhia, prefixo))
                        System.out.println("A pilha já está cheia! " + pilha.getTopo() + "/" + pilha.getAviao().length);
                    else
                        System.out.println("Avião da Companhia " + companhia + " e prefixo " + prefixo + " foi empilhado com sucesso! " + pilha.getTopo() + "/" + pilha.getAviao().length);
                    break;
                case 2:
                    Aviao decolou = pilha.pop();
                    if (decolou == null) 
                        System.out.println("Erro ao decolar avião do topo");
                    else
                        System.out.println("Avião da Companhia " + decolou.getCompanhia() + " e prefixo " + decolou.getPrefixo() + " decolou com sucesso! " + pilha.getTopo() + "/" + pilha.getAviao().length);
                    break;
                case 3:
                    pilha.imprimirPilha();
                    break;
                default:
                    break;
            }
        } while (opc != 0);
        System.out.println("Saindo...");
    }
}
