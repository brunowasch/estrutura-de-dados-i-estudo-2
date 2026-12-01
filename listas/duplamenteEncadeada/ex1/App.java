package listas.duplamenteEncadeada.ex1;

import java.util.Scanner;
public class App {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ListaDuplamenteEncadeada lista = new ListaDuplamenteEncadeada();
        int opcao;
        System.out.println("Lista Duplamente Encadeada");
        do {
            System.out.println("1 - Adicionar no início");
            System.out.println("2 - Adicionar no fim");
            System.out.println("3 - Remover o primeiro");
            System.out.println("4 - Remover o último");
            System.out.println("5 - Remover desejado");
            System.out.println("6 - Imprimir de início para fim");
            System.out.println("7 - Imprimir de fim para início");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = scanner.nextInt();
            switch (opcao) {
                case 1:
                    System.out.print("Digite um número para adicionar no início: ");
                    int numeroInicio = scanner.nextInt();
                    lista.adicionarNoInicio(numeroInicio);
                    break;
                case 2:
                    System.out.print("Digite um número para adicionar no fim: ");
                    int numeroFim = scanner.nextInt();
                    lista.adicionarNoFim(numeroFim);
                    break;
                case 3:
                    if (lista.removerPrimeiro())
                        System.out.println("Primeiro elemento removido com sucesso.");
                    else 
                        System.out.println("A lista está vazia. Não é possível remover o primeiro elemento.");
                    break;
                case 4:
                    if (lista.removerUltimo())
                        System.out.println("Último elemento removido com sucesso.");
                    else
                        System.out.println("A lista está vazia. Não é possível remover o último elemento.");
                    break;
                case 5:
                    System.out.print("Digite um número para remover: ");
                    int numeroRemover = scanner.nextInt();
                    if (lista.removerDesejado(numeroRemover))
                        System.out.println("Elemento " + numeroRemover + " removido com sucesso.");
                    else
                        System.out.println("Elemento " + numeroRemover + " não encontrado na lista.");
                    break;
                case 6:
                    lista.imprimirInicioAoFim();
                    break;
                case 7:
                    lista.imprimirFimAoInicio();
                    break;
                case 0:
                    System.out.println("Saindo...");
                    break;
                default:
                    System.out.println("Opção inválida. Tente novamente.");
            }
        } while (opcao != 0);
        scanner.close();
    }
}
