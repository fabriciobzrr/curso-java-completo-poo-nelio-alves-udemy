import java.util.Scanner;

public class exec03 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int A = input.nextInt();
        int B = input.nextInt();
        int C = input.nextInt();
        int D = input.nextInt();

        double tot = (A * B - C * D);

        System.out.println("DIF: " + tot);

        input.close();
    }
}
