// Exercício 28 – Relatório de alunos
import java.util.Scanner;

public class Array28 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String[] nomes = new String[5];
        double[] notas = new double[5];

        // O mesmo índice liga os dois arrays: nomes[0] é dono de notas[0]
        for (int i = 0; i < nomes.length; i++) {
            System.out.print("Nome do aluno " + (i + 1) + ": ");
            nomes[i] = scanner.nextLine();
            System.out.print("Nota de " + nomes[i] + ": ");
            notas[i] = scanner.nextDouble();
            scanner.nextLine(); // limpa o Enter que o nextDouble deixa para trás
        }

        System.out.println("\n----- RELATÓRIO -----");
        for (int i = 0; i < nomes.length; i++) {
            String situacao;
            if (notas[i] >= 7) {
                situacao = "Aprovado";
            } else {
                situacao = "Reprovado";
            }
            // %s = texto | %.2f = número com 2 casas decimais
            System.out.printf("%s - Nota: %.2f - %s%n", nomes[i], notas[i], situacao);
        }

        scanner.close();
    }
}
