import java.util.*;

public class Main {
    public static void main(String[] args) {
        System.out.println(new Scanner(System.in) instanceof Scanner sc && (Integer) sc.nextInt() instanceof Integer a && (Integer) sc.nextInt() instanceof Integer b
                ? Math.abs(a - b) <= 1 && a + b > 0 ? "YES" : "NO" : "");
    }
}
