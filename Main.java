import java.util.Optional;
import java.util.Scanner;

public class Main {
  static Optional<Integer> safeParse(String s) {
    try {
      return Optional.of(Integer.parseInt(s));
    } catch (NumberFormatException e) {
      return Optional.empty();
    }
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    String line = sc.nextLine();
    System.out.println(safeParse(line).map(n -> n * 2).orElse(-1));
  }
}
