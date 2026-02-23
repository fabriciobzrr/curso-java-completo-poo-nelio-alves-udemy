package application;

import java.util.Scanner;
import entities.Account;

public class Program {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Account account;

        System.out.print("Número da conta: ");
        int number = sc.nextInt();
        System.out.print("Nome do titular: ");
        sc.nextLine();
        String name = sc.nextLine();
        System.out.print("Deseja realizar um depósito inicial? (s/n) ");
        char answer = sc.next().charAt(0);
        if (answer == 's') {
            System.out.print("Digite o valor de depósito: ");
            double initialDeposit = sc.nextDouble();
             account = new Account(number, name, initialDeposit);
        } else {
            account = new Account(number, name);
        }

        System.out.println();
        System.out.println("Dados da conta:");
        System.out.println(account);

        System.out.println();
        System.out.print("Nova operação? (s/n) ");
        char answer2 = sc.next().charAt(0);
        if (answer2 == 's') {
            System.out.print("Digite 1 para saque ou 2 para deposito? ");
            char answer3 = sc.next().charAt(0);
            if (answer3 == '1') {
                System.out.print("Digite o valor a sacar: ");
                double withdraw = sc.nextDouble();
                account.withdraw(withdraw);

                System.out.println();
                System.out.println("Dados atualizados:");
                System.out.println(account);
            } else if (answer3 == '2') {
                System.out.print("Digite o valor a depositar: ");
                double deposit = sc.nextDouble();
                account.deposit(deposit);

                System.out.println();
                System.out.println("Dados atualizados:");
                System.out.println(account);
            } else {
                System.out.println("Opção inválida!");
            }
        } else {
            System.out.println("Operação encerrada!");
        }

        sc.close();
    }
}
