package application;

import java.util.Scanner;
import entities.ModuloAluno;

public class Program {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ModuloAluno aluno = new ModuloAluno();

        System.out.println("Digite o nome do aluno: ");
        aluno.nome = sc.next();

        System.out.println("Digite 3 notas: ");
        aluno.nota1 = sc.nextDouble();
        aluno.nota2 = sc.nextDouble();
        aluno.nota3 = sc.nextDouble();

        double totalNota = aluno.calcMedia();

        System.out.printf("Nota final: %.2f%n", totalNota);

        double pointsRemain =  aluno.missPoints();

        if (totalNota < 60.0) {
            System.out.println("Falhou");
            System.out.printf("Faltam %.2f Pontos%n", aluno.missPoints());
        }
        sc.close();
    }
}
