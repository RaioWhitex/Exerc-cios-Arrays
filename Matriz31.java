// Exercício 31 – Criar matriz 2 por 3
import java.util.Scanner;

public class Matriz31 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[][] matriz = new int[2][3]; // 2 linhas, 3 colunas

        // matriz.length = nº de linhas | matriz[i].length = nº de colunas da linha i
        for (int i = 0; i < matriz.length; i++) {           // percorre as linhas
            for (int j = 0; j < matriz[i].length; j++) {    // percorre as colunas
                System.out.print("Digite o valor da posição [" + i + "][" + j + "]: ");
                matriz[i][j] = scanner.nextInt();
            }
        }

        System.out.println("\nMatriz:");
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.print(matriz[i][j] + "\t"); // \t = tabulação (alinha as colunas)
            }
            System.out.println(); // terminou a linha: pula para a próxima
        }

        scanner.close();
    }
}
