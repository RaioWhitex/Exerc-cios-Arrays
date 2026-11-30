// Exercício 41 – Diagonal secundária
import java.util.Scanner;

public class Matriz41 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[][] matriz = new int[3][3];

        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.print("Digite o valor da posição [" + i + "][" + j + "]: ");
                matriz[i][j] = scanner.nextInt();
            }
        }

        System.out.println("\nMatriz:");
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.print(matriz[i][j] + "\t");
            }
            System.out.println();
        }

        // Diagonal secundária: [0][2], [1][1], [2][0]
        // A coluna é sempre (último índice - linha): 2 - 0 = 2, 2 - 1 = 1, 2 - 2 = 0
        System.out.print("\nDiagonal secundária: ");
        for (int i = 0; i < matriz.length; i++) {
            int j = matriz.length - 1 - i;
            System.out.print(matriz[i][j] + " ");
        }
        System.out.println();

        scanner.close();
    }
}
