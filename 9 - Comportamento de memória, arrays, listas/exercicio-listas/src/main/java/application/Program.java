package application;

import entities.Employee;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class Program {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.print("Quantos empregados deseja registrar? ");
        int n = sc.nextInt();

        List<Employee> list = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            System.out.println();
            System.out.println("Employee #" + (i + 1) + ":");
            System.out.print("Id: ");
            Integer id = sc.nextInt();
            while (hasId(list, id)) {
                System.out.println("Id já existe.");
                System.out.println("Tente novamente!");
                System.out.print("Id: ");
                id = sc.nextInt();
            }

            System.out.print("Nome: ");
            sc.nextLine();
            String name = sc.nextLine();
            System.out.print("Salario: ");
            Double salary = sc.nextDouble();

            Employee e = new Employee(id, name, salary);
            list.add(e);
        }

        System.out.println();
        System.out.print("Selecione o ID do empregado a aumentar o salário: ");
        int idFind = sc.nextInt();
        Employee emp = list.stream().filter(x -> x.getId() == idFind).findFirst().orElse(null);
//        Integer position = findId(list, idFind);
        if (emp == null) {
            System.out.println("Id não encontrado.");
        } else {
            System.out.print("Qual a porcentagem a ser acrescentada? ");
            Double percentage = sc.nextDouble();
            emp.increaseSalary(percentage);
        }

        System.out.println();
        System.out.println("Lista atualizada de funcionários: ");
        for (Employee e : list) {
            System.out.println(e);
        }

        sc.close();
    }

    public static boolean hasId(List<Employee> list, int id) {
        Employee emp = list.stream().filter(x -> x.getId() == id).findFirst().orElse(null);
        return emp != null;
    }

//    public static Integer findId(List<Employee> list, int id) {
//        for (int i = 0; i < list.size(); i++) {
//            if (list.get(i).getId() == id) {
//                return i;
//            }
//        }
//        return null;
//    }
}
