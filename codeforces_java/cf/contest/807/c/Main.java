import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.print(new Scanner(System.in) instanceof Scanner sc && (Integer) sc.nextInt() instanceof Integer t
                ? IntStream.range(0, t).mapToObj(i -> (Long) sc.nextLong() instanceof Long x && (Long) sc.nextLong() instanceof Long y && (Long) sc.nextLong() instanceof Long p0
                        && (Long) sc.nextLong() instanceof Long q0 && (Long) java.math.BigInteger.valueOf(p0).gcd(java.math.BigInteger.valueOf(q0)).longValue() instanceof Long g
                        && (Long) (p0 / g) instanceof Long p && (Long) (q0 / g) instanceof Long q
                                ? (Long) (p - q == 0 ? (x - y == 0 ? 0L : -1L) : p == 0 ? (x != 0 ? -1L : q * ((y + q - 1) / q) - y)
                                        : q * Math.max((x + p - 1) / p, (y - x + q - p - 1) / (q - p)) - y)
                                : (Long) 0L).map(String::valueOf).collect(Collectors.joining("\n")) : "");
    }
}
