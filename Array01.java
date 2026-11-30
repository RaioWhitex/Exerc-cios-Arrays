// Exercício 1 – Guardando nomes
import java.util.Scanner;

public class Array01 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String[] nomes = new String[5];

        // Preenche o array (i vai de 0 a 4; i + 1 mostra 1 a 5 para o usuário)
        for (int i = 0; i < nomes.length; i++) {
            System.out.print("Digite o nome do aluno " + (i + 1) + ": ");
            nomes[i] = scanner.nextLine();
        }

        // Exibe o array
        System.out.println("\nNomes cadastrados:");
        for (int i = 0; i < nomes.length; i++) {
            System.out.println((i + 1) + " - " + nomes[i]);
        }

        scanner.close();
    }
}
