// Exercício 19 – Trocar primeiro e último valor
import java.util.Scanner;

public class Array19 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] numeros = new int[5];

        for (int i = 0; i < numeros.length; i++) {
            System.out.print("Digite o número " + (i + 1) + ": ");
            numeros[i] = scanner.nextInt();
        }

        System.out.print("\nAntes da troca:  ");
        for (int i = 0; i < numeros.length; i++) {
            System.out.print(numeros[i] + " ");
        }

        int ultimo = numeros.length - 1;   // índice da última posição
        int temporario = numeros[0];       // 1. guarda o primeiro
        numeros[0] = numeros[ultimo];      // 2. primeiro recebe o último
        numeros[ultimo] = temporario;      // 3. último recebe o primeiro guardado

        System.out.print("\nDepois da troca: ");
        for (int i = 0; i < numeros.length; i++) {
            System.out.print(numeros[i] + " ");
        }
        System.out.println();

        scanner.close();
    }
}
