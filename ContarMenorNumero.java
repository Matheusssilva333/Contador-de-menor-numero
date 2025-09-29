import java.util.Scanner;

public class ContarMenorNumero {
    public static void main(String[] args) {
        int[] numeros = new int[8];
        int menorNumero = Integer.MAX_VALUE;
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite 8 números inteiros:");
        for (int i = 0; i < numeros.length; i++) {
            System.out.print("Número " + (i + 1) + ": ");
            while (!scanner.hasNextInt()) {
                System.out.println("Por favor, digite um número inteiro válido!");
                scanner.next(); // descarta entrada inválida
                System.out.print("Número " + (i + 1) + ": ");
            }
            numeros[i] = scanner.nextInt();
            if (numeros[i] < menorNumero) {
                menorNumero = numeros[i];
            }
        }

        System.out.println("\nO menor número digitado é: " + menorNumero);

        scanner.close();
    }
}
