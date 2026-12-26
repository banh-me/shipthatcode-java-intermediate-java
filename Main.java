import java.util.Arrays;
import java.util.Scanner;

public class Main {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    String line = sc.nextLine();
    int result =
        Arrays.stream(line.split(" "))
            .mapToInt(Integer::parseInt)
            .filter(n -> n % 2 == 0)
            .map(n -> n * n)
            .sum();

    System.out.println(result);
  }
}
