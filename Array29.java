// Exercício 29 – Menu de busca
// Obs.: incluí a opção 4 - Sair para o menu repetir (do while) até o usuário sair
import java.util.Scanner;

public class Array29 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String[] produtos = new String[5];
        int opcao;

        for (int i = 0; i < produtos.length; i++) {
            System.out.print("Nome do produto " + (i + 1) + ": ");
            produtos[i] = scanner.nextLine();
        }

        do {
            System.out.println("\n===== MENU =====");
            System.out.println("1 - Listar todos os produtos");
            System.out.println("2 - Buscar produto pelo nome");
            System.out.println("3 - Mostrar quantidade de produtos cadastrados");
            System.out.println("4 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = scanner.nextInt();
            scanner.nextLine(); // limpa o Enter antes do próximo nextLine

            switch (opcao) {
                case 1:
                    System.out.println("Produtos cadastrados:");
                    for (int i = 0; i < produtos.length; i++) {
                        System.out.println((i + 1) + " - " + produtos[i]);
                    }
                    break;

                case 2:
                    System.out.print("Digite o nome do produto: ");
                    String busca = scanner.nextLine();
                    boolean encontrado = false;
                    for (int i = 0; i < produtos.length; i++) {
                        if (produtos[i].equalsIgnoreCase(busca)) { // ignora maiúsculas/minúsculas
                            System.out.println("Produto encontrado: " + produtos[i] + " (posição " + i + ")");
                            encontrado = true;
                        }
                    }
                    if (!encontrado) {
                        System.out.println("Produto não encontrado.");
                    }
                    break;

                case 3:
                    System.out.println("Quantidade de produtos cadastrados: " + produtos.length);
                    break;

                case 4:
                    System.out.println("Saindo...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }
        } while (opcao != 4);

        scanner.close();
    }
}
