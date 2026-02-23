package application;

import entities.Calculator;
import java.util.Scanner;


public class Program {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Calculator calculator = new Calculator();

        System.out.print("Nome: ");
        calculator.nome = input.next();

        System.out.print("Salário: ");
        calculator.salario = input.nextDouble();

        System.out.print("Imposto: ");
        calculator.imposto = input.nextDouble();

        double salarioLiquido = calculator.calcSalarioLiquido();

        System.out.println("Empregado: " + calculator);

        System.out.print("Qual a porcentagem a incrementar no salário? ");
        double porcentagem = input.nextDouble();
        calculator.incSalario(porcentagem);

        System.out.println("Salário atualizado: " + calculator);


        input.close();

    }
}
