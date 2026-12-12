import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.println(new Scanner(System.in) instanceof Scanner sc && (Long) sc.nextLong() instanceof Long n && (Long) sc.nextLong() instanceof Long l && (Long) sc.nextLong() instanceof Long r
                ? n == 1 ? r - l + 1 : n == 2 ? (r - l + 1) * (r - l) : n > 25 ? 0
                : (Integer) (int) IntStream.rangeClosed(1, 4000).filter(x -> LongStream.range(0, n - 1).reduce(1L, (a, b) -> Math.min(a * x, r + 1)) <= r).count() instanceof Integer L
                    && new IntBinaryOperator[1] instanceof IntBinaryOperator[] G && (G[0] = (a, b) -> b == 0 ? a : G[0].applyAsInt(b, a % b)) != null
                    && LongStream.rangeClosed(0, L).map(x -> LongStream.range(0, n - 1).reduce(1L, (a, b) -> Math.min(a * x, r + 1))).toArray() instanceof long[] P
                    ? 2 * IntStream.rangeClosed(2, L).mapToLong(p -> IntStream.range(1, p).filter(q -> r / P[p] >= (l + P[q] - 1) / P[q] && G[0].applyAsInt(p, q) == 1)
                        .mapToLong(q -> Math.max(0, r / P[p] - (l + P[q] - 1) / P[q] + 1)).sum()).sum() : "" : "");
    }
}
