import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(new Scanner(System.in) instanceof Scanner sc && (Long) sc.nextLong() instanceof Long n && (Long) sc.nextLong() instanceof Long k
                ? (n / k) % 2 == 1 ? "YES" : "NO" : "");
    }
}
