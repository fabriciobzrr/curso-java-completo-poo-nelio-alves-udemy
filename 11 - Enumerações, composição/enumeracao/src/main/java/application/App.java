package application;

import entities.Order;
import entities.enums.OrderStatus;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class App {
    public static void main(String[] args) {

        LocalDate today = LocalDate.now();

        Order order = new Order(2331, today, OrderStatus.PENDING_PAYMENT);

        OrderStatus os1 = OrderStatus.PROCESSING;
        OrderStatus os2 = OrderStatus.valueOf("SHIPPED");
        OrderStatus os3 = OrderStatus.valueOf("DELIVERED");

        System.out.println(order);

        System.out.println(os1.toString());
        System.out.println(os2.toString());
        System.out.println(os3.toString());

    }
}
