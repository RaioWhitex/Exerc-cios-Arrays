// Exercício 49 – Vendas por vendedor
// Cada linha é um vendedor, cada coluna é uma venda
import java.util.Scanner;

public class Matriz49 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double[][] vendas = new double[3][4]; // 3 vendedores x 4 vendas
        double[] totais = new double[3];      // arrays numéricos já começam com 0

        for (int i = 0; i < vendas.length; i++) {
            System.out.println("Vendedor " + (i + 1) + ":");
            for (int j = 0; j < vendas[i].length; j++) {
                System.out.print("  Venda " + (j + 1) + ": R$ ");
                vendas[i][j] = scanner.nextDouble();
            }
        }

        // Total de cada vendedor = soma da sua linha
        System.out.println("\nTotal vendido por vendedor:");
        for (int i = 0; i < vendas.length; i++) {
            for (int j = 0; j < vendas[i].length; j++) {
                totais[i] += vendas[i][j];
            }
            System.out.printf("Vendedor %d: R$ %.2f%n", i + 1, totais[i]);
        }

        // Descobre o maior total (mesma ideia do exercício "Maior número")
        double maiorTotal = totais[0];
        int melhorVendedor = 0;
        for (int i = 1; i < totais.length; i++) {
            if (totais[i] > maiorTotal) {
                maiorTotal = totais[i];
                melhorVendedor = i;
            }
        }

        System.out.printf("%nQuem mais vendeu: Vendedor %d (R$ %.2f)%n", melhorVendedor + 1, maiorTotal);
        scanner.close();
    }
}
