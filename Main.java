import java.util.Scanner;

public class Main {
  static class Pair<A, B> {
    private A first;
    private B second;

    Pair(A first, B second) {
      this.first = first;
      this.second = second;
    }

    @Override
    public String toString() {
      return "(%s, %s)".formatted(first.toString(), second.toString());
    }
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    Pair<String, Integer> p = new Pair<>("Ada", 36);
    System.out.println(p);
  }
}
