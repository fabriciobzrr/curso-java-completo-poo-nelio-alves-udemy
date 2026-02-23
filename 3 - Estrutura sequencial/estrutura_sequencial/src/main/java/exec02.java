import java.util.Scanner;

public class exec02 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int raio = input.nextInt();

        double area = 3.14159 * raio * raio;

        System.out.println("Area: " + area);

        input.close();
    }
}
