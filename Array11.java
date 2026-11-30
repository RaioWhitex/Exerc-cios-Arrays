// Exercício 11 – Buscar nome
import java.util.Scanner;

public class Array11 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String[] nomes = new String[5];

        for (int i = 0; i < nomes.length; i++) {
            System.out.print("Digite o nome do aluno " + (i + 1) + ": ");
            nomes[i] = scanner.nextLine();
        }

        System.out.print("\nDigite o nome para pesquisar: ");
        String nomePesquisado = scanner.nextLine();

        boolean encontrado = false;
        for (int i = 0; i < nomes.length; i++) {
            // String se compara com .equals(), nunca com ==
            // (para ignorar maiúsculas/minúsculas: .equalsIgnoreCase())
            if (nomePesquisado.equals(nomes[i])) {
                encontrado = true;
            }
        }

        if (encontrado) {
            System.out.println(nomePesquisado + " foi encontrado!");
        } else {
            System.out.println(nomePesquisado + " não foi encontrado.");
        }

        scanner.close();
    }
}
