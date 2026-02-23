package application;

import java.util.ArrayList;
import java.util.List;

public class Program {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();

        list.add(2);
        list.add(25);
        list.add(243);
        list.add(2432);
        list.add(2, 44444);
//        list.removeIf(a -> a.equals(44444));
        list.removeIf(a -> String.valueOf(a).startsWith("2"));

        for (int el : list) {
            System.out.println(el);
        }

        System.out.println("==============================");
        List<String> list2 = new ArrayList<>();
        list2.add("243");
        list2.add("1243");
        list2.add("5343");
        list2.add("32432");
        list2.add("2332");
        list2.removeIf(el -> el.charAt(0) == '2');

        for (String el : list2) {
            System.out.println(el);
        }

    }
}
