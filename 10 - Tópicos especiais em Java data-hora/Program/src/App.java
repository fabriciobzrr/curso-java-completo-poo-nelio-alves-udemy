import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nome: ");
        String nome = sc.next();
        System.out.print("Idade: ");
        Integer idade = sc.nextInt();
        System.out.print("Sexo: (F/M) ");
        String sexo = sc.next().toUpperCase();

        while (sexo.equals("M") && sexo.equals("F")) {
            System.out.println("Sexo inválido");
            System.out.print("Sexo: ");
            sexo = sc.next().toUpperCase();
        }
        
        Pessoa p1 = new Pessoa(nome, idade, sexo);
        System.out.println(p1);
        System.out.print("É maior de idade? ");
        p1.maiorIdade();

        sc.close();
    }
}