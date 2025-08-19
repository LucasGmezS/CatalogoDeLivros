package com.biblioteca.livros;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ApiClient apiClient = new ApiClient(); // Agora esta linha funciona!
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== MENU ===");
            System.out.println("1. Buscar livro");
            System.out.println("2. Sair");
            System.out.print("Escolha: ");

            int opcao = scanner.nextInt();
            scanner.nextLine(); // Limpa o buffer

            switch (opcao) {
                case 1:
                    System.out.print("Digite o livro a buscar: ");
                    String busca = scanner.nextLine();
                    String resposta = apiClient.buscarLivros(busca);
                    System.out.println("Dados recebidos:\n" + resposta); // Mostra o JSON bruto
                    break;
                case 2:
                    System.out.println("Saindo...");
                    System.exit(0);
                default:
                    System.out.println("Opção inválida!");
            }
        }
    }
}
