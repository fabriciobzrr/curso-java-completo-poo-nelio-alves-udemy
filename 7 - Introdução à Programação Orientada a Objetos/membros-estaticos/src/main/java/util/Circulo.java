package util;

public class Circulo {

    // Membro estático
    public static final double NUMERO_PI = 3.14159;

    public static double circunferencia(double raio) {
        return 2.0 * NUMERO_PI * raio;
    }

    public static double volume(double raio) {
        return 4.0 * NUMERO_PI * raio * raio * raio / 3.0;
    }
}
