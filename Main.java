import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class Main {

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int n = Integer.parseInt(sc.nextLine());
    List<String> words = new ArrayList<>();

    for (int i = 0; i < n; i++) {
      String line = sc.nextLine();
      words.add(line);
    }

    words.sort(Comparator.comparingInt(String::length));
    words.forEach(System.out::println);
  }
}
