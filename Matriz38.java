// Exercício 38 – Boletim com nomes
// nomes[i] e a linha i da matriz notas são do mesmo aluno
import java.util.Scanner;

public class Matriz38 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String[] nomes = new String[4];
        double[][] notas = new double[4][3];

        for (int i = 0; i < nomes.length; i++) {
            System.out.print("Nome do aluno " + (i + 1) + ": ");
            nomes[i] = scanner.nextLine();
        }

        for (int i = 0; i < notas.length; i++) {
            System.out.println("Notas de " + nomes[i] + ":");
            for (int j = 0; j < notas[i].length; j++) {
                System.out.print("  Nota " + (j + 1) + ": ");
                notas[i][j] = scanner.nextDouble();
            }
        }

        System.out.println("\n================ BOLETIM ================");
        for (int i = 0; i < nomes.length; i++) {
            double soma = 0;
            System.out.print(nomes[i] + " | Notas: ");
            for (int j = 0; j < notas[i].length; j++) {
                System.out.printf("%.2f  ", notas[i][j]);
                soma += notas[i][j];
            }

            double media = soma / notas[i].length;
            String situacao;
            if (media >= 7) {
                situacao = "Aprovado";
            } else {
                situacao = "Reprovado";
            }
            System.out.printf("| Média: %.2f | %s%n", media, situacao);
        }

        scanner.close();
    }
}
