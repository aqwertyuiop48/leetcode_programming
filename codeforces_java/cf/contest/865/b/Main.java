import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(Arrays.stream(new String(System.in.readAllBytes()).trim().split("\\s+")).mapToLong(Long::parseLong).toArray() instanceof long[] t
                && (Integer) (int) t[0] instanceof Integer n && (Long) t[1] instanceof Long S && (Long) 0xFFFFFL instanceof Long M
                && ((BiFunction<long[], Long, Long>) ((arr, r) -> new long[]{r} instanceof long[] st
                        ? Arrays.stream(arr).map(k -> (Long) Math.min(st[0], k & M) instanceof Long tk && (st[0] -= tk) >= 0 ? tk * (k >> 20) : 0).sum() : 0L)) instanceof BiFunction<long[], Long, Long> cost
                && IntStream.range(0, n).filter(i -> t[3 * i + 3] >= t[3 * i + 4]).mapToLong(i -> ((t[3 * i + 3] - t[3 * i + 4]) << 20) | t[3 * i + 2]).sorted().toArray() instanceof long[] g1
                && IntStream.range(0, n).filter(i -> t[3 * i + 3] < t[3 * i + 4]).mapToLong(i -> ((t[3 * i + 4] - t[3 * i + 3]) << 20) | t[3 * i + 2]).sorted().toArray() instanceof long[] g2
                && (Long) Arrays.stream(g1).map(k -> k & M).sum() instanceof Long r1x && (Long) Arrays.stream(g2).map(k -> k & M).sum() instanceof Long r2x
                && (Long) (r1x % S) instanceof Long r1 && (Long) (r2x % S) instanceof Long r2
                ? IntStream.range(0, n).mapToLong(i -> t[3 * i + 2] * Math.max(t[3 * i + 3], t[3 * i + 4])).sum()
                        - (r1 == 0 || r2 == 0 || r1 + r2 > S ? 0L : Math.min(cost.apply(g1, r1), cost.apply(g2, r2))) : "");
    }
}
