// Exercício 30 – Sistema simples de estoque
import java.util.Scanner;

public class Array30 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String[] produtos = new String[5];
        int[] quantidades = new int[5];

        // Mesmo índice: produtos[i] tem quantidades[i] unidades
        for (int i = 0; i < produtos.length; i++) {
            System.out.print("Nome do produto " + (i + 1) + ": ");
            produtos[i] = scanner.nextLine();
            System.out.print("Quantidade em estoque: ");
            quantidades[i] = scanner.nextInt();
            scanner.nextLine(); // limpa o Enter que o nextInt deixa para trás
        }

        System.out.println("\nProdutos com estoque abaixo de 5 unidades:");
        boolean temEstoqueBaixo = false;
        for (int i = 0; i < produtos.length; i++) {
            if (quantidades[i] < 5) {
                System.out.println(produtos[i] + " - " + quantidades[i] + " unidade(s)");
                temEstoqueBaixo = true;
            }
        }

        if (!temEstoqueBaixo) {
            System.out.println("Nenhum produto com estoque baixo.");
        }

        scanner.close();
    }
}
