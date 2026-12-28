import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

public class Main {

  public static void main(String[] args) throws IOException {
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    LocalDate a = LocalDate.parse(br.readLine(), formatter);
    LocalDate b = LocalDate.parse(br.readLine(), formatter);

    long between = ChronoUnit.DAYS.between(a, b);
    System.out.println(between);
  }
}
