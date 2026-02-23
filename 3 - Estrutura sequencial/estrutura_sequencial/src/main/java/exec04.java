import java.util.Scanner;

public class exec04 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int num = input.nextInt();
        int hours = input.nextInt();
        double vlhour = input.nextDouble();

        double tot = hours * vlhour;

        System.out.println("Num: " + num);
        System.out.printf("Salary: $ %.2f%n", tot);

        input.close();
    }
}
