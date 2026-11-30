// Exercício 22 – Comparar dois arrays
import java.util.Scanner;

public class Array22 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] array1 = new int[5];
        int[] array2 = new int[5];

        System.out.println("Valores do primeiro array:");
        for (int i = 0; i < array1.length; i++) {
            System.out.print("Posição " + i + ": ");
            array1[i] = scanner.nextInt();
        }

        System.out.println("Valores do segundo array:");
        for (int i = 0; i < array2.length; i++) {
            System.out.print("Posição " + i + ": ");
            array2[i] = scanner.nextInt();
        }

        // Começa supondo que são iguais; uma única diferença já muda para false
        boolean iguais = true;
        for (int i = 0; i < array1.length; i++) {
            if (array1[i] != array2[i]) {
                iguais = false;
            }
        }

        if (iguais) {
            System.out.println("\nOs arrays são iguais.");
        } else {
            System.out.println("\nOs arrays são diferentes.");
        }

        scanner.close();
    }
}
