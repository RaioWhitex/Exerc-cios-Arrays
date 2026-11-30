// Exercício 16 – Criar segundo array com o dobro
import java.util.Scanner;

public class Array16 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] numeros = new int[5];
        int[] dobros = new int[5];

        for (int i = 0; i < numeros.length; i++) {
            System.out.print("Digite o número " + (i + 1) + ": ");
            numeros[i] = scanner.nextInt();
        }

        // Cada posição do novo array recebe o dobro da mesma posição do original
        for (int i = 0; i < numeros.length; i++) {
            dobros[i] = numeros[i] * 2;
        }

        System.out.print("\nArray original: ");
        for (int i = 0; i < numeros.length; i++) {
            System.out.print(numeros[i] + " ");
        }

        System.out.print("\nArray dobrado:  ");
        for (int i = 0; i < dobros.length; i++) {
            System.out.print(dobros[i] + " ");
        }
        System.out.println();

        scanner.close();
    }
}
