// Exercício 50 – Estoque por loja
// Cada linha é uma loja, cada coluna é um produto
import java.util.Scanner;

public class Matriz50 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[][] estoque = new int[3][5];      // 3 lojas x 5 produtos
        int[] totalPorLoja = new int[3];
        int[] totalPorProduto = new int[5];

        for (int i = 0; i < estoque.length; i++) {
            System.out.println("Loja " + (i + 1) + ":");
            for (int j = 0; j < estoque[i].length; j++) {
                System.out.print("  Quantidade do produto " + (j + 1) + ": ");
                estoque[i][j] = scanner.nextInt();
            }
        }

        // Total por loja = soma da linha
        System.out.println("\nTotal de produtos por loja:");
        for (int i = 0; i < estoque.length; i++) {
            for (int j = 0; j < estoque[i].length; j++) {
                totalPorLoja[i] += estoque[i][j];
            }
            System.out.println("Loja " + (i + 1) + ": " + totalPorLoja[i] + " unidades");
        }

        // Total por produto = soma da coluna (o for de fora controla a coluna)
        System.out.println("\nTotal de cada produto (todas as lojas):");
        for (int j = 0; j < estoque[0].length; j++) {
            for (int i = 0; i < estoque.length; i++) {
                totalPorProduto[j] += estoque[i][j];
            }
            System.out.println("Produto " + (j + 1) + ": " + totalPorProduto[j] + " unidades");
        }

        // Loja com mais produtos
        int maiorTotal = totalPorLoja[0];
        int lojaMaior = 0;
        for (int i = 1; i < totalPorLoja.length; i++) {
            if (totalPorLoja[i] > maiorTotal) {
                maiorTotal = totalPorLoja[i];
                lojaMaior = i;
            }
        }

        System.out.println("\nLoja com mais produtos: Loja " + (lojaMaior + 1) + " (" + maiorTotal + " unidades)");
        scanner.close();
    }
}
