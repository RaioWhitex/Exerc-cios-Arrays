// Exercício 27 – Contar nomes que começam com a letra A
import java.util.Scanner;

public class Array27 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String[] nomes = new String[6];
        int contador = 0;

        for (int i = 0; i < nomes.length; i++) {
            System.out.print("Digite o nome " + (i + 1) + ": ");
            nomes[i] = scanner.nextLine();
        }

        for (int i = 0; i < nomes.length; i++) {
            char primeiraLetra = nomes[i].charAt(0); // charAt(0) = primeiro caractere
            // char usa aspas simples ('A'); conta também quem digitou em minúscula
            if (primeiraLetra == 'A' || primeiraLetra == 'a') {
                contador++;
            }
        }

        System.out.println("\nNomes que começam com A: " + contador);
        scanner.close();
    }
}
