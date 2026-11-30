// Exercício 5 – Maior número
import java.util.Scanner;

public class Array05 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] numeros = new int[6];

        for (int i = 0; i < numeros.length; i++) {
            System.out.print("Digite o número " + (i + 1) + ": ");
            numeros[i] = scanner.nextInt();
        }

        // Começa com o primeiro valor (e não com 0, que falharia se todos fossem negativos)
        int maior = numeros[0];
        for (int i = 1; i < numeros.length; i++) { // i = 1: a posição 0 já foi usada
            if (numeros[i] > maior) {
                maior = numeros[i];
            }
        }

        System.out.println("Maior número digitado: " + maior);
        scanner.close();
    }
}
