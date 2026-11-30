// Exercício 40 – Soma da diagonal principal
import java.util.Scanner;

public class Matriz40 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[][] matriz = new int[3][3];
        int soma = 0;

        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.print("Digite o valor da posição [" + i + "][" + j + "]: ");
                matriz[i][j] = scanner.nextInt();
            }
        }

        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                if (i == j) { // só soma quando linha = coluna
                    soma += matriz[i][j];
                }
            }
        }

        System.out.println("\nSoma da diagonal principal: " + soma);
        scanner.close();
    }
}
