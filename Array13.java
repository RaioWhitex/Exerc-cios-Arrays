// Exercício 13 – Contar repetição de um número
import java.util.Scanner;

public class Array13 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] numeros = new int[10];

        for (int i = 0; i < numeros.length; i++) {
            System.out.print("Digite o número " + (i + 1) + ": ");
            numeros[i] = scanner.nextInt();
        }

        System.out.print("\nDigite o número que deseja pesquisar: ");
        int busca = scanner.nextInt();

        int contador = 0;
        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i] == busca) {
                contador++;
            }
        }

        System.out.println("O número " + busca + " aparece " + contador + " vez(es).");
        scanner.close();
    }
}
