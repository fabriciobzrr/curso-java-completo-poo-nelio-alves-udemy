package application;

import entities.Rent;

import java.util.Locale;
import java.util.Scanner;

public class Program {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        Rent[] quartos = new Rent[10];

        System.out.print("Quantos quartos você deseja alugar? ");
        int n = sc.nextInt();

        while (n > 10) {
            System.out.println("Você pode alugar até 10 quartos.");
            System.out.println("Máximo: 10 quartos.");
            System.out.print("Quantos quartos você deseja alugar? ");
            n = sc.nextInt();
        }

        for (int i = 1; i <= n; i++) {
            System.out.println();
            System.out.printf("Rent %d#:%n", i);
            System.out.print("Nome: ");
            sc.nextLine();
            String nome = sc.nextLine();
            System.out.print("Email: ");
            String email = sc.next();
            System.out.print("Quarto: ");
            int quarto = sc.nextInt();
            quartos[quarto] = new Rent(nome, email);
        }

        System.out.println();
        System.out.println("Quartos ocupados: ");
        for (int i = 0; i < quartos.length; i++) {
            if (quartos[i] != null) {
                System.out.printf("%d: %s%n", i, quartos[i]);
            }
        }


        sc.close();
    }
}
