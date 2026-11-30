// Exercício 26 – Mostrar nomes com mais de 5 letras
import java.util.Scanner;

public class Array26 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String[] nomes = new String[6];

        for (int i = 0; i < nomes.length; i++) {
            System.out.print("Digite o nome " + (i + 1) + ": ");
            nomes[i] = scanner.nextLine();
        }

        // Atenção: nomes[i].length() (com parênteses) = tamanho da String
        //          nomes.length      (sem parênteses) = tamanho do array
        System.out.println("\nNomes com mais de 5 letras:");
        for (int i = 0; i < nomes.length; i++) {
            if (nomes[i].length() > 5) {
                System.out.println(nomes[i] + " (" + nomes[i].length() + " letras)");
            }
        }

        scanner.close();
    }
}
