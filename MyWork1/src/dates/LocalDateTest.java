package dates;

import java.time.*;

public class LocalDateTest {
    public static void main(String[] args) {
        LocalDate date = LocalDate.now();
        System.out.println(date);
        LocalDate specificDate = LocalDate.of(1986, 11, 23);
        System.out.println(specificDate);

        LocalDate epohDate = LocalDate.EPOCH;
        System.out.println(epohDate);

        LocalDate day2502018 = LocalDate.ofYearDay(2018, 250);
        System.out.println(day2502018);

        LocalTime localTime = LocalTime.now();
        System.out.println("Текущее время: " + localTime);

        //получаем текущее время
        LocalDateTime today = LocalDateTime.now();
        System.out.println("Получаем текущее время и дату: " + today);

        //передаем время и дату в качестве аргументов
        LocalDateTime randDate = LocalDateTime.of(1986, 11, 23, 11, 12, 23);
        System.out.println("Указанная дата: " + randDate);

        //время через определенный период
        LocalDateTime dateTime = LocalDateTime.ofEpochSecond(20000, 0, ZoneOffset.UTC);
        System.out.println(dateTime);

        //работа с часовыми поясами
        ZoneId zone1 = ZoneId.of("Asia/Kolkata");
        ZoneId zone2 = ZoneId.of("Asia/Tokyo");
        LocalTime time1 = LocalTime.now(zone1);
        LocalTime time2 = LocalTime.now(zone2);
        System.out.println("India time zone: " + time1);
        System.out.println("Japan time zone: " + time2);

    }
}
