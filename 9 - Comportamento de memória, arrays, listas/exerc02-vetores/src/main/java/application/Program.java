package application;

import java.util.Locale;
import java.util.Scanner;
import entities.Product;

public class Program {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        Product[] products = new Product[n];
        for (int i = 0; i < products.length; i++) {
            sc.nextLine();
            String nome = sc.nextLine();
            double preco = sc.nextDouble();
            products[i] = new Product(nome, preco);
        }

        double total = 0.0;
        for (int i = 0; i < products.length; i++) {
            total += products[i].getPreco();
        }

        double media = total / products.length;

        System.out.printf("%.2f%n", media);

        sc.close();
    }
}
