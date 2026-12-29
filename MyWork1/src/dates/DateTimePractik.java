package dates;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class DateTimePractik {
    public static void main(String[] args) {
        LocalDateTime date1 = LocalDateTime.of(2010, 4, 5, 1, 1, 1);
        System.out.println(date1.format(DateTimeFormatter.ofPattern("dd-MM-yyyy")));
        LocalDateTime date2 = LocalDateTime.of(2020, 11, 16, 1, 1, 1);
        System.out.println(date2.format(DateTimeFormatter.ofPattern("dd-MM-yyyy")));
        System.out.println(date2.minusYears(date1.getYear()).getYear());
        System.out.println(Duration.between(date1, date2).toDays());
    }
}
