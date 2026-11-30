// Exercício 20 – Verificar número repetido
import java.util.Scanner;

public class Array20 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] numeros = new int[6];

        for (int i = 0; i < numeros.length; i++) {
            System.out.print("Digite o número " + (i + 1) + ": ");
            numeros[i] = scanner.nextInt();
        }

        boolean repetido = false;
        for (int i = 0; i < numeros.length; i++) {
            // j começa em i + 1: compara só com as PRÓXIMAS posições
            // (assim não compara o número com ele mesmo nem repete comparações)
            for (int j = i + 1; j < numeros.length; j++) {
                if (numeros[i] == numeros[j]) {
                    repetido = true;
                }
            }
        }

        if (repetido) {
            System.out.println("Existe número repetido.");
        } else {
            System.out.println("Não existe número repetido.");
        }

        scanner.close();
    }
}
