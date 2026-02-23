package application;

import util.Circulo;

import java.util.Locale;
import java.util.Scanner;
import util.Circulo;

public class Main {


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Locale.setDefault(Locale.US);
        Circulo circulo = new Circulo();

        System.out.println("Digite o valor do raio: ");

        double raio = sc.nextDouble();

        double c = Circulo.circunferencia(raio);
        double v = Circulo.volume(raio);

        System.out.printf("Circunferencia: %.2f%n", c);
        System.out.printf("Volume: %.2f%n", v);
        System.out.printf("Valor de PI: %.2f%n", Circulo.NUMERO_PI);

        sc.close();
    }


}
