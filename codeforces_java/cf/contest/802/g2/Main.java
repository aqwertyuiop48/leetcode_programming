import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.println((Integer) new Scanner(System.in).nextInt() instanceof Integer n && (Integer) Math.max(1, (int) Math.cbrt(n)) instanceof Integer z && (Integer) (n % z) instanceof Integer u && (Integer) ((n - u) / z - u) instanceof Integer K && (Integer) (int) Math.sqrt(K) instanceof Integer p0 && (Integer) (p0 * p0 > K ? p0 - 1 : (p0 + 1) * (p0 + 1) <= K ? p0 + 1 : p0) instanceof Integer p
                ? "a" + "b".repeat(u) + "c" + "b".repeat(K % p) + "a".repeat(p - 1) + "b".repeat(K / p) + "c".repeat(z) + " abc" : "");
    }
}
