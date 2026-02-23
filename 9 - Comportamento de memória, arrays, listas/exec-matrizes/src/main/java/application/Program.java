package application;

import java.util.Locale;
import java.util.Scanner;

public class Program {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int m = sc.nextInt();

        int[][] mat = new int[n][m];

        for (int i = 0; i < mat.length; i++) {
            for (int j = 0; j < mat[i].length; j++) {
                mat[i][j] = sc.nextInt();
            }
        }

        int x = sc.nextInt();

        for (int i = 0; i < mat.length; i++) {
            for (int j = 0; j < mat[i].length; j++) {
                if (mat[i][j] == x) {
                    System.out.println("Position" + i + ":" + j);
                    // Se j for maior que 0 que é a primeira coluna
                    // Só olha para a esquerda se não estiver na primeira coluna.
                    if (j > 0) {
                        System.out.print("Esquerda: " + mat[i][j-1]);
                    }
                    // Se i for maior que 0 que é a primeira linha
                    // Só olha para cima se não estiver na primeira linha.
                    if (i > 0) {
                        System.out.print("Cima: " + mat[i-1][j]);
                    }
                    // Se j for menor que a última coluna
                    // Só olha para a direita se não estiver na última coluna.
                    if (j < mat[i].length - 1) {
                        System.out.print("Direita: " + mat[i][j+1]);
                    }
                    // Se i for menor que a última linha
                    // Só olha para baixo se não estiver na última linha.
                    if (i < mat.length - 1) {
                        System.out.print("Baixo: " + mat[i+1][j]);
                    }
                }
            }
        }

        sc.close();
    }
}
