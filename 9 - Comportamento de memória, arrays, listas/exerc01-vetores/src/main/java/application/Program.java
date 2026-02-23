package application;

import java.util.Locale;
import java.util.Scanner;
import entities.Calculator;

public class Program {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        int number = sc.nextInt();
        double[] vet = new double[number];

        for(int i = 0; i < number; i++){
            vet[i] = sc.nextDouble();
        }

        double total = 0.0;
        for (int i = 0; i < number; i++) {
            total = total + vet[i];
        }

        double media = total / number;
        System.out.printf("%.2f%n", media);
        sc.close();
    }
}
