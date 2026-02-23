package entities;

public class Objeto {

    public double base;
    public double altura;

    public double calcArea() {
        return base * altura;
    }

    public double calcPerimetro() {
        return 2 * (base + altura);
    }

    public double calcDiagonal() {
        return Math.sqrt(Math.pow(base, 2) + Math.pow(altura, 2));
    }
}
