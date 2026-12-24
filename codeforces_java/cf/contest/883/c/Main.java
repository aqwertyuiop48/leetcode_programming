import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(new Scanner(System.in) instanceof Scanner sc && IntStream.range(0, 9).mapToLong(i -> sc.nextLong()).toArray() instanceof long[] v
                && (Long) v[0] instanceof Long f && (Long) v[1] instanceof Long T && (Long) v[2] instanceof Long t0
                && (Long) (v[4] <= v[7] ? v[3] : v[6]) instanceof Long a1 && (Long) (v[4] <= v[7] ? v[4] : v[7]) instanceof Long t1 && (Long) (v[4] <= v[7] ? v[5] : v[8]) instanceof Long p1
                && (Long) (v[4] <= v[7] ? v[6] : v[3]) instanceof Long a2 && (Long) (v[4] <= v[7] ? v[7] : v[4]) instanceof Long t2 && (Long) (v[4] <= v[7] ? v[8] : v[5]) instanceof Long p2
                && (Long) (t1 < t0 ? (f + a1 - 1) / a1 : 0L) instanceof Long X && (Long) Long.MAX_VALUE instanceof Long INF
                && (Long) (f * t0 - T) instanceof Long c0 && (Long) (t0 - t2) instanceof Long d2
                && (Long) LongStream.rangeClosed(0, X).map(x -> c0 + Math.min(f, x * a1) * (t1 - t0) <= 0 ? x * p1 : d2 <= 0 || (c0 + Math.min(f, x * a1) * (t1 - t0) + d2 - 1) / d2 > f - Math.min(f, x * a1) ? INF : x * p1 + ((c0 + Math.min(f, x * a1) * (t1 - t0) + d2 - 1) / d2 + a2 - 1) / a2 * p2).min().getAsLong() instanceof Long best
                ? best - INF == 0 ? -1 : best : "");
    }
}
