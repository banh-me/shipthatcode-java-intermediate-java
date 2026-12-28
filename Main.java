import java.io.BufferedReader;
import java.io.InputStreamReader;

public class Main {

  public static void main(String[] args) {
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    long nonEmpty = br.lines().filter(s -> !s.trim().isEmpty()).count();
    System.out.println(nonEmpty);
  }
}
