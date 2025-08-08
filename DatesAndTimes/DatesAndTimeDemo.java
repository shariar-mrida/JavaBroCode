
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class DatesAndTimeDemo{
    public static void main(String[] args) {
        // How to work with Dates & Times using Java
        // (LocalDate, LocalTime, LocalDateTime, UTC timestamp)
        LocalDate date = LocalDate.now();
        LocalTime time = LocalTime.now();
        LocalDateTime dateTime = LocalDateTime.now();
        Instant instant = Instant.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss dd-MM-yyyy");
        String currentDateTime = dateTime.format(formatter);
        LocalDate dateOf = LocalDate.of(2025,5,20);
        LocalDateTime dateTimeOf1 = LocalDateTime.of(2024,12,25,12,0,0);
        LocalDateTime dateTimeOf2 = LocalDateTime.of(2025,12,25,12,0,0);
        // System.out.println(instant);
        // System.out.println(dateTime);
        // System.out.println(time);
        // System.out.println(date);
        // System.out.println(currentDateTime);
        // System.out.println(dateTimeOf1);
        // System.out.println(dateOf);
        if(dateTimeOf1.isBefore(dateTimeOf2)){
            System.out.println(dateTimeOf1 + " is earlier than "+ dateTimeOf2);
        }
        else if(dateTimeOf1.isAfter(dateTimeOf2)){
            System.out.println(dateTimeOf1 + " is later than "+ dateTimeOf2);
        }
        else if(dateTimeOf1.isEqual(dateTimeOf2)){
            System.out.println(dateTimeOf2+" is equals to "+ dateTimeOf1);
        }
    }
}