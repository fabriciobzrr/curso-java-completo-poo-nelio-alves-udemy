import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Quantidade de avaliações: ");
        int n = input.nextInt();
        double[] notas = new double[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Digite uma nota: ");
            notas[i] = input.nextDouble();
        }
        double soma = 0;
        for (int i = 0; i < n; i++) {
            soma += notas[i];
        }
        double media = soma / n;

        System.out.printf("Média: %.1f%n", media);
    }
}
