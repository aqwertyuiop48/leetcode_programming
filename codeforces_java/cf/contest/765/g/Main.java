
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw
                && (Integer) (int) IntStream.range(0, raw.length).filter(i -> raw[i] > 32).findFirst().getAsInt() instanceof Integer st0
                && (Integer) (int) IntStream.range(st0, raw.length).filter(i -> raw[i] <= 32).findFirst().orElse(raw.length) instanceof Integer en0
                && new String(raw, st0, en0 - st0).toCharArray() instanceof char[] c && (Integer) c.length instanceof Integer len
                && (Integer) (int) IntStream.range(0, len).filter(i -> c[i] == '0').count() instanceof Integer nz
                && new int[raw.length / 2 + 4] instanceof int[] o && new int[4] instanceof int[] st
                && IntStream.rangeClosed(en0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((st[1] = st[1] * 10 + x - 48) | (st[2] = 1)) < 0 : st[2] == 1 && ((o[st[0]++] = st[1]) | (st[1] = 0) | (st[2] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n
                && new long[n] instanceof long[] prime
                && IntStream.range(0, n).allMatch(i -> (prime[i] = o[1 + 2 * i]) > 0)
                && new long[3] instanceof long[] r
                && (r[2] = 1) > 0
                && IntStream.range(0, n).allMatch(i -> (r[0] = 1) > 0 && (r[1] = prime[i] % 1000000007) >= 0 && (Long) ((long) o[2 + 2 * i] - 1) instanceof Long e
                        && IntStream.range(0, 30).allMatch(t -> ((e >> t & 1) == 0 || (r[0] = r[0] * r[1] % 1000000007) >= 0) && (r[1] = r[1] * r[1] % 1000000007) >= 0)
                        && (r[2] = r[2] * r[0] % 1000000007) >= 0)
                && (Long) r[2] instanceof Long mult
                && Arrays.stream(prime).sorted().toArray() instanceof long[] pr
                && (Integer) (int) Arrays.stream(pr).filter(p -> p <= len).count() instanceof Integer k
                && new long[nz + 1] instanceof long[] dp && new long[nz + 1] instanceof long[] nx && (dp[0] = 1) > 0
                && IntStream.range(k, n).allMatch(i -> IntStream.rangeClosed(0, nz).allMatch(t -> (dp[nz - t] = ((pr[i] - len + nz - (nz - t)) % 1000000007 * dp[nz - t] + (nz - t > 0 ? (long) (nz - t) * dp[nz - t - 1] : 0)) % 1000000007) >= 0))
                && new long[1 << 20] instanceof long[] K && new long[1 << 20] instanceof long[] V && new long[1 << 20] instanceof long[] ks && new long[1 << 20] instanceof long[] vs && new int[]{1} instanceof int[] cnt
                && IntStream.of(0).peek(z -> vs[0] = 1).sum() == 0
                && IntStream.range(0, k).allMatch(i -> IntStream.of(0).peek(z -> Arrays.fill(K, -1L)).sum() == 0
                        && LongStream.range(0, pr[i]).allMatch(j -> LongStream.iterate(j, w -> w < len, w -> w + pr[i]).anyMatch(w -> c[(int) w] == '1')
                                || (Long) LongStream.iterate(j, w -> w < len, w -> w + pr[i]).reduce(0L, (d, w) -> d | 1L << w) instanceof Long d
                                && IntStream.range(0, cnt[0]).allMatch(t -> (Long) (ks[t] | d) instanceof Long key && (Integer) (int) ((key * 0x9E3779B97F4A7C15L) >>> 44) instanceof Integer h
                                        && IntStream.range(0, 1 << 20).anyMatch(z -> K[(h + z) & 1048575] == key ? (V[(h + z) & 1048575] = (V[(h + z) & 1048575] + vs[t]) % 1000000007) >= 0 : K[(h + z) & 1048575] == -1 && (K[(h + z) & 1048575] = key) == key && (V[(h + z) & 1048575] = vs[t]) >= 0))
                                || true)
                        && (cnt[0] = 0) == 0
                        && IntStream.range(0, 1 << 20).allMatch(x -> K[x] == -1 || ((ks[cnt[0]] = K[x]) >= 0 & (vs[cnt[0]++] = V[x]) >= 0)))
                && (Long) IntStream.range(0, cnt[0]).mapToLong(t -> dp[nz - Long.bitCount(ks[t])] * vs[t] % 1000000007).reduce(0L, (x, y) -> (x + y) % 1000000007) instanceof Long nways
                ? nways * mult % 1000000007 + "\n" : "");
    }
}
