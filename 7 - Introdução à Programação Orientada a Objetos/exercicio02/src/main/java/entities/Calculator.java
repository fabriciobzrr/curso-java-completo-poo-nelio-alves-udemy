package entities;

public class Calculator {
    public String nome;
    public double salario;
    public double imposto;

    public double calcSalarioLiquido() {
        return salario - imposto;
    }
    public void incSalario(double porcentagem) {
        salario += salario * porcentagem / 100;
    }

    public String toString() {
        return nome + ", $ " + String.format("%.2f", calcSalarioLiquido());
    }
}
