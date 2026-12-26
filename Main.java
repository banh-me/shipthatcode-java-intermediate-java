import java.util.Scanner;
import java.util.function.Function;

public class Main {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();

    Function<Integer, Integer> compute = val -> val * val + 1;

    System.out.println(compute.apply(n));
  }
}
