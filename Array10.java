// Exercício 10 – Notas acima da média
import java.util.Scanner;

public class Array10 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double[] notas = new double[5];
        double soma = 0;

        // 1º laço: preenche o array e já vai somando
        for (int i = 0; i < notas.length; i++) {
            System.out.print("Digite a nota " + (i + 1) + ": ");
            notas[i] = scanner.nextDouble();
            soma += notas[i];
        }

        double media = soma / notas.length;
        System.out.printf("%nMédia: %.2f%n", media);

        // 2º laço: compara cada nota com a média
        System.out.println("Notas acima da média:");
        for (int i = 0; i < notas.length; i++) {
            if (notas[i] > media) {
                System.out.printf("%.2f%n", notas[i]);
            }
        }

        scanner.close();
    }
}
