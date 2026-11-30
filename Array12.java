// Exercício 12 – Buscar número e posição
import java.util.Scanner;

public class Array12 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] numeros = new int[8];

        for (int i = 0; i < numeros.length; i++) {
            System.out.print("Digite o número " + (i + 1) + ": ");
            numeros[i] = scanner.nextInt();
        }

        System.out.print("\nDigite o número que deseja buscar: ");
        int busca = scanner.nextInt();

        boolean encontrado = false;
        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i] == busca) {
                System.out.println("Número " + busca + " encontrado na posição " + i);
                encontrado = true;
            }
        }

        if (!encontrado) { // ! = "não"
            System.out.println("Número " + busca + " não existe no array.");
        }

        scanner.close();
    }
}
