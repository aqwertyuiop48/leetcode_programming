import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.println(new Scanner(System.in) instanceof Scanner sc && (Long) sc.nextLong() instanceof Long a && (Long) sc.nextLong() instanceof Long b
                && LongStream.rangeClosed(1, 1000000).filter(d -> a % d == 0).flatMap(d -> LongStream.of(d, a / d)).filter(x -> x > 1).distinct().toArray() instanceof long[] cand
                && new long[]{a, b, 0} instanceof long[] h
                && IntStream.range(0, 64).allMatch(z -> h[1] == 0 || (Long) java.math.BigInteger.valueOf(h[0]).gcd(java.math.BigInteger.valueOf(h[1])).longValue() instanceof Long g
                        && (h[0] /= g) > 0 && (h[1] /= g) >= 0
                        && (h[0] == 1 ? (h[2] += h[1]) >= 0 && (h[1] = 0) == 0
                                : (Long) LongStream.of(cand).filter(c -> h[0] % c == 0).map(c -> h[1] % c).min().getAsLong() instanceof Long d && (h[2] += d) >= 0 && (h[1] -= d) >= 0))
                ? h[2] : "");
    }
}
