import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String s = "estudando java em casa";

        String[] words = s.split(" ");

        for (int i = 0; i < words.length; i++) {
            System.out.println(words[i]);
        }

        input.close();
    }
}
