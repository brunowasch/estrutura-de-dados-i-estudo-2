package listas.simplesmenteEncadeada.ex2;

import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        ListaSimplesmenteEncadeada lista = new ListaSimplesmenteEncadeada();
        Scanner scanner = new Scanner(System.in);
        System.out.println("Lista Simplesmente Encadeada!");
        int opc;
        do {
            System.out.println("Selecione uma opção:");
            System.out.println("1 - Adicionar cabeça");
            System.out.println("2 - Adicionar próximo nodo");
            System.out.println("3 - Adicionar nodo numa posição N");
            System.out.println("4 - Remover nodo numa posição N");
            System.out.println("5 - Imprimir lista");
            System.out.println("0 - Sair");
            opc = scanner.nextInt();
            scanner = new Scanner(System.in);
            switch (opc) {
                case 1:
                    System.out.print("Valor inteiro: ");
                    int valor = scanner.nextInt();
                    scanner = new Scanner(System.in);
                    System.out.print("Nome: ");
                    String nome = scanner.nextLine();
                    lista.adicionarCabeca(valor, nome);
                    break;
                case 2:
                    System.out.print("Valor inteiro: ");
                    valor = scanner.nextInt();
                    scanner = new Scanner(System.in);
                    System.out.print("Nome: ");
                    nome = scanner.nextLine();
                    lista.adicionarNodo(valor, nome);
                    break;
                case 3: 
                    System.out.println("Posição que será inserido (escolha um número entre 0 e " + lista.getContador() + "):");
                    int pos = scanner.nextInt();
                    System.out.print("Valor inteiro: ");
                    valor = scanner.nextInt();
                    scanner = new Scanner(System.in);
                    System.out.print("Nome: ");
                    nome = scanner.nextLine();
                    lista.adicionarNodoNaPosicao(pos, valor, nome);
                    break;
                case 4: 
                    System.out.println("Posição que será removido (escolha um número entre 0 e " + lista.getContador() + "):");
                    pos = scanner.nextInt();
                    lista.removerNodoNaPosicao(pos);
                case 5:
                    lista.imprimirLista();
                default:
                    break;
            }
        } while (opc != 0);
        System.out.println("Saindo...");
        scanner.close();
    }
}
