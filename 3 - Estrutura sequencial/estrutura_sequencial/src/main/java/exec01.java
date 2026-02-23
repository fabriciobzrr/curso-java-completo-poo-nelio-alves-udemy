import java.util.Scanner;

public class exec01 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int num1 = input.nextInt();
        int num2 = input.nextInt();

        int soma = num1 + num2;

        System.out.println("Soma: " + soma);

        input.close();
    }
}
