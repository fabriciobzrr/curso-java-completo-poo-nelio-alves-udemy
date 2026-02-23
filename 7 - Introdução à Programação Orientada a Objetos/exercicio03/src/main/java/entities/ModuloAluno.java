package entities;

public class ModuloAluno {

    public String nome;
    public double nota1;
    public double nota2;
    public double nota3;

    public double calcMedia() {
        return nota1 + nota2 + nota3;
    }

    public double missPoints() {
        if (calcMedia() < 60) {
            return 60.0 - calcMedia();
        } else {
            return 0.0;
        }
    }
}
