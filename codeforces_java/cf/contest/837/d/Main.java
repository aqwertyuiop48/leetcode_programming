import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.println(new Scanner(System.in) instanceof Scanner sc && (Integer) sc.nextInt() instanceof Integer n && (Integer) sc.nextInt() instanceof Integer k
                && LongStream.iterate(1, v -> v * 5).limit(26).toArray() instanceof long[] p5
                && new int[n] instanceof int[] t2 && new int[n] instanceof int[] t5
                && IntStream.range(0, n).allMatch(i -> (Long) sc.nextLong() instanceof Long v && (t2[i] = Long.numberOfTrailingZeros(v)) >= 0
                        && (t5[i] = (int) IntStream.rangeClosed(1, 25).filter(e -> v % p5[e] == 0).count()) >= 0)
                && (Integer) (t5[0] * 0 + IntStream.of(t5).sum() + 1) instanceof Integer F
                && new int[(k + 1) * F] instanceof int[] dp && IntStream.range(0, dp.length).allMatch(q -> (dp[q] = -1) < 0)
                && (dp[0] = 0) == 0 && new int[1] instanceof int[] sm
                && IntStream.range(0, n).allMatch(i -> (Integer) Math.min(i, k - 1) instanceof Integer J && (Integer) (sm[0] + 1) instanceof Integer S
                        && IntStream.range(0, (J + 1) * S).allMatch(idx -> dp[(J - idx / S) * F + idx % S] < 0 || dp[(J - idx / S + 1) * F + idx % S + t5[i]] >= dp[(J - idx / S) * F + idx % S] + t2[i]
                                || (dp[(J - idx / S + 1) * F + idx % S + t5[i]] = dp[(J - idx / S) * F + idx % S] + t2[i]) >= 0)
                        && (sm[0] += t5[i]) >= 0)
                ? IntStream.range(0, F).map(f -> dp[k * F + f] < 0 ? 0 : Math.min(f, dp[k * F + f])).max().getAsInt() : "");
    }
}
