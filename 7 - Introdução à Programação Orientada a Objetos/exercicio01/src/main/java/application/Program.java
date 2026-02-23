package application;

import java.util.Scanner;
import entities.Objeto;

public class Program {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Objeto objeto = new Objeto();

        System.out.print("Digite a base: ");
        objeto.base = input.nextDouble();

        System.out.print("Digite a altura: ");
        objeto.altura = input.nextDouble();

        double area = objeto.calcArea();
        double perimetro = objeto.calcPerimetro();
        double diagonal = objeto.calcDiagonal();

        System.out.printf("Area: %.2f%n", area);
        System.out.printf("Perimetro: %.2f%n", perimetro);
        System.out.printf("Diagonal: %.2f%n", diagonal);

        input.close();
    }
}
