package application;

import java.util.Scanner;
import util.CurrencyConverter;

public class Program {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Preço do dolar: ");
        CurrencyConverter.price = sc.nextDouble();

        System.out.print("Quantidade: ");
        CurrencyConverter.quantity = sc.nextDouble();

        System.out.printf("Quantidade em reais: %.2f%n", CurrencyConverter.calcTax());



        sc.close();
    }
}
