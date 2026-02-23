package Data_Hora.convertendo_hora_global;

import java.time.Duration;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.temporal.ChronoUnit;

public class App {
  public static void main (String[] args){

    Instant d3 = Instant.parse("2026-02-18T20:03:22Z");
    LocalDate d4 = LocalDate.now();
    LocalDateTime d6 = LocalDateTime.parse("2026-02-18T20:03:22");
    LocalDateTime d7 = LocalDateTime.parse("2026-02-18T23:25:22");

    
    LocalDate res1 = LocalDate.ofInstant(d3, ZoneId.systemDefault());
    LocalDate res2 = LocalDate.ofInstant(d3, ZoneId.of("Portugal"));
    LocalDateTime res3 = LocalDateTime.ofInstant(d3, ZoneId.systemDefault());
    LocalDateTime res4 = LocalDateTime.ofInstant(d3, ZoneId.of("Portugal"));

    LocalDate newDate = d4.withDayOfMonth(20).withMonth(1).withYear(2030);
    LocalDate nextWeek = d4.minusWeeks(1);
    LocalDate nextMonth = d4.plusMonths(1);
    LocalDate nextYear = d4.plusYears(1);

    Instant newInstant = d3.plusSeconds(1000);
    Instant pastInstant = d3.minus(5, ChronoUnit.DAYS);

    Duration time1 = Duration.between(d6, d7);
    System.out.println("time1: " + time1.toMinutes());  
  }
}
