package application;

import java.util.Scanner;
import entities.Product;

public class Program {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        Product newProduct = new Product();

        System.out.println("Entrada de produtos.");

        System.out.print("Nome do produto: ");
        newProduct.name = input.next();

        System.out.print("Preço do produto: ");
        newProduct.price = input.nextDouble();

        System.out.print("Quantidade em estoque: ");
        newProduct.quantity = input.nextInt();

        System.out.println();
        System.out.println("Dados do produto: " + newProduct);

        System.out.println();
        System.out.print("Entrada de produtos: ");
        int quantity = input.nextInt();
        newProduct.addProduct(quantity);

        System.out.println();
        System.out.println("Dados atualizados: " + newProduct);

        System.out.println();
        System.out.print("Saída de produtos: ");
        quantity = input.nextInt();
        newProduct.removeProduct(quantity);

        System.out.println();
        System.out.println("Dados atualizados: " + newProduct);

        input.close();
    }
}
