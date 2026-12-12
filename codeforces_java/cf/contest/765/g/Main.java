import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(new String(System.in.readAllBytes()).trim().split("\\s+") instanceof String[] tk
                && tk[0].toCharArray() instanceof char[] c && (Integer) c.length instanceof Integer len
                && (Integer) (int) IntStream.range(0, len).filter(i -> c[i] == '0').count() instanceof Integer nz
                && (Integer) Integer.parseInt(tk[1]) instanceof Integer n
                && new long[n] instanceof long[] prime
                && IntStream.range(0, n).allMatch(i -> (prime[i] = Long.parseLong(tk[2 + 2 * i])) > 0)
                && new long[3] instanceof long[] r
                && (r[2] = 1) > 0
                && IntStream.range(0, n).allMatch(i -> (r[0] = 1) > 0 && (r[1] = prime[i] % 1000000007) >= 0 && (Long) (Long.parseLong(tk[3 + 2 * i]) - 1) instanceof Long e
                        && IntStream.range(0, 30).allMatch(t -> ((e >> t & 1) == 0 || (r[0] = r[0] * r[1] % 1000000007) >= 0) && (r[1] = r[1] * r[1] % 1000000007) >= 0)
                        && (r[2] = r[2] * r[0] % 1000000007) >= 0)
                && (Long) r[2] instanceof Long mult
                && Arrays.stream(prime).sorted().toArray() instanceof long[] pr
                && (Integer) (int) Arrays.stream(pr).filter(p -> p <= len).count() instanceof Integer k
                && new long[nz + 1] instanceof long[] dp && new long[nz + 1] instanceof long[] nx && (dp[0] = 1) > 0
                && IntStream.range(k, n).allMatch(i -> IntStream.rangeClosed(0, nz).allMatch(t -> (dp[nz - t] = ((pr[i] - len + nz - (nz - t)) % 1000000007 * dp[nz - t] + (nz - t > 0 ? (long) (nz - t) * dp[nz - t - 1] : 0)) % 1000000007) >= 0))
                && new ArrayList<HashMap<Long, Long>>(List.of(new HashMap<Long, Long>(Map.of(0L, 1L)))) instanceof ArrayList<HashMap<Long, Long>> H
                && IntStream.range(0, k).allMatch(i -> new HashMap<Long, Long>() instanceof HashMap<Long, Long> next
                        && LongStream.range(0, pr[i]).allMatch(j -> LongStream.iterate(j, w -> w < len, w -> w + pr[i]).anyMatch(w -> c[(int) w] == '1')
                                || (Long) LongStream.iterate(j, w -> w < len, w -> w + pr[i]).reduce(0L, (d, w) -> d | 1L << w) instanceof Long d
                                && H.get(0).entrySet().stream().allMatch(e -> next.merge(e.getKey() | d, e.getValue(), (x, y) -> (x + y) % 1000000007) != null))
                        && H.set(0, next) != null)
                && (Long) H.get(0).entrySet().stream().mapToLong(e -> dp[nz - Long.bitCount(e.getKey())] * e.getValue() % 1000000007).reduce(0L, (x, y) -> (x + y) % 1000000007) instanceof Long nways
                ? nways * mult % 1000000007 + "\n" : "");
    }
}
