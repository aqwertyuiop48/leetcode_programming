import java.util.*;

public class Main {
    public static void main(String[] args) {
        System.out.println(new Scanner(System.in) instanceof Scanner sc && (Long) sc.nextLong() instanceof Long n && (Long) sc.nextLong() instanceof Long k ? (k == 0 || n - k == 0 ? 0 : 1) + " " + Math.min(2 * k, n - k) : "");
    }
}
