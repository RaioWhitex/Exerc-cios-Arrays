// Exercício 37 – Média de cada aluno
// Cada linha é um aluno, cada coluna é uma nota
import java.util.Scanner;

public class Matriz37 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double[][] notas = new double[4][3]; // 4 alunos x 3 notas

        for (int i = 0; i < notas.length; i++) {
            System.out.println("Aluno " + (i + 1) + ":");
            for (int j = 0; j < notas[i].length; j++) {
                System.out.print("  Nota " + (j + 1) + ": ");
                notas[i][j] = scanner.nextDouble();
            }
        }

        System.out.println("\nMédia de cada aluno:");
        for (int i = 0; i < notas.length; i++) {
            double soma = 0;
            for (int j = 0; j < notas[i].length; j++) {
                soma += notas[i][j];
            }
            double media = soma / notas[i].length;
            System.out.printf("Aluno %d: %.2f%n", i + 1, media); // %d = número inteiro
        }

        scanner.close();
    }
}
