package application;

import java.util.Locale;
import java.util.Scanner;

public class Program {
    public static void main(String[] args) {
        int x = 10;

        Object obj = x;
        System.out.println(x);

        int z = (int) obj;
        System.out.println(z);

        String[] vect = new String[] {"John", "Red", "Yaw"};

        for (int i = 0; i < vect.length; i++) {
            System.out.println(vect[i]);
        }

        for (String nome : vect) {
            System.out.println(nome);
        }
    }
}
