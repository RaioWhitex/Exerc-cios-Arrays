// Exercício 4 – Média de notas
import java.util.Scanner;

public class Array04 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double[] notas = new double[4];
        double soma = 0;

        for (int i = 0; i < notas.length; i++) {
            System.out.print("Digite a nota " + (i + 1) + ": ");
            notas[i] = scanner.nextDouble();
        }

        for (int i = 0; i < notas.length; i++) {
            soma += notas[i];
        }

        double media = soma / notas.length;

        // %.2f = número com 2 casas decimais | %n = quebra de linha
        System.out.printf("Média final: %.2f%n", media);
        scanner.close();
    }
}
