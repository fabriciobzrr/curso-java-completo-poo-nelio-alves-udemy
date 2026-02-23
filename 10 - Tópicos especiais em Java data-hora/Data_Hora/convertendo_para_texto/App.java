package Data_Hora.convertendo_para_texto;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

public class App {
  public static void main (String[] args){
    LocalDate d0 = LocalDate.now();
    LocalDate d1 = LocalDate.parse("2026-02-18");
    LocalDateTime d2 = LocalDateTime.parse("2026-02-18T17:03:59");
    Instant d3 = Instant.parse("2026-02-18T20:03:22Z");

    DateTimeFormatter fmt1 = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    DateTimeFormatter fmt2 = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm").withZone(ZoneId.systemDefault());

    System.out.println(d0);
    System.out.println(d0.format(fmt1));
    System.out.println(fmt1.format(d0));
    System.out.println(d1.format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
    System.out.println(fmt2.format(d3));

  }
}
