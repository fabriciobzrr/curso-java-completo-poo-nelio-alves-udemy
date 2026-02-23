package application;

import java.util.Locale;
import java.util.Scanner;

public class Program {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.print("Quantas pessoas serão digitadas? ");
        int n = sc.nextInt();
        String[] nomes = new String[n];
        int[] idades = new int[n];
        double[] alturas = new double[n];

        for (int i = 0; i < n; i++) {
            System.out.println("=========================");
            System.out.printf("Dados da %dª pessoa: %n", i+1);
            System.out.print("Digite o nome: ");
            nomes[i] = sc.next();
            System.out.print("Digite o idade: ");
            idades[i] = sc.nextInt();
            System.out.print("Digite o altura: ");
            alturas[i] = sc.nextDouble();
        }

        double total = 0.0;
        for (int i = 0; i < n; i++) {
            total += alturas[i];
        }

        double media = total / n;
        System.out.println("=========================");
        System.out.printf("Media: %.2f%n", media);

        int count = 0;
        for (int i = 0; i < n; i++) {
            if (idades[i] < 16) {
                count++;
            }
        }

        double percentual = count * 100.0 / n;
        System.out.printf("Pessoas menores de 16 anos: %.1f%%%n", percentual);

        for (int i = 0; i < n; i++) {
            if (idades[i] < 16) {
                System.out.printf("%s%n", nomes[i]);
            }
        }

        sc.close();
    }
}
