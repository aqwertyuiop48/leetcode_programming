import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.println(new Scanner(System.in) instanceof Scanner sc && (Long) sc.nextLong() instanceof Long l && (Long) sc.nextLong() instanceof Long r
                && (Long) sc.nextLong() instanceof Long x && (Long) sc.nextLong() instanceof Long y && (Long) sc.nextLong() instanceof Long k
                ? Math.max(x, (l + k - 1) / k) <= Math.min(y, r / k) ? "YES" : "NO" : "");
    }
}
