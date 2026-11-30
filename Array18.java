// Exercício 18 – Maior e menor nota
import java.util.Scanner;

public class Array18 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double[] notas = new double[6];

        for (int i = 0; i < notas.length; i++) {
            System.out.print("Digite a nota " + (i + 1) + ": ");
            notas[i] = scanner.nextDouble();
        }

        double maior = notas[0];
        double menor = notas[0];
        double soma = 0;

        // Um único laço faz as três coisas: soma, maior e menor
        for (int i = 0; i < notas.length; i++) {
            soma += notas[i];
            if (notas[i] > maior) {
                maior = notas[i];
            }
            if (notas[i] < menor) {
                menor = notas[i];
            }
        }

        double media = soma / notas.length;

        System.out.printf("%nMaior nota: %.2f%n", maior);
        System.out.printf("Menor nota: %.2f%n", menor);
        System.out.printf("Média da turma: %.2f%n", media);
        scanner.close();
    }
}
