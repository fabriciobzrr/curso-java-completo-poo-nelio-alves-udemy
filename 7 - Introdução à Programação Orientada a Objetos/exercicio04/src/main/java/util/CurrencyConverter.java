package util;

public class CurrencyConverter {

    public static double price;
    public static double quantity;
    public static final double IOF_TAX = 6;

    public static double calcAmount() {
        return price * quantity;
    }

    public static double calcTax() {
        return (calcAmount() * IOF_TAX / 100) + calcAmount();
    }

}
