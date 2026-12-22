
import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw
                && (Integer) (int) IntStream.range(0, raw.length).filter(i -> raw[i] > 32).findFirst().getAsInt() instanceof Integer st0
                && (Integer) (int) IntStream.range(st0, raw.length).filter(i -> raw[i] <= 32).findFirst().orElse(raw.length) instanceof Integer en0
                && new String(raw, st0, en0 - st0).toCharArray() instanceof char[] c && (Integer) c.length instanceof Integer len
                && (Integer) (int) IntStream.range(0, len).filter(i -> c[i] == '1').count() instanceof Integer no
                && (Long) IntStream.range(0, len).filter(i -> c[i] == '1').mapToLong(i -> 1L << i).sum() instanceof Long ones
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
                && Arrays.stream(pr).filter(p -> p >= len).toArray() instanceof long[] bp
                && Arrays.stream(pr).filter(p -> p < len && 2 * p < len).toArray() instanceof long[] ap
                && Arrays.stream(pr).filter(p -> p < len && 2 * p >= len).toArray() instanceof long[] tp
                && (Integer) ap.length instanceof Integer nA && (Integer) tp.length instanceof Integer nT
                && new long[len + 1] instanceof long[] Bg
                && IntStream.rangeClosed(0, len).allMatch(k -> (Bg[k] = 1) > 0)
                && Arrays.stream(bp).allMatch(p -> IntStream.rangeClosed(0, len).allMatch(k -> (Bg[k] = Bg[k] * (p - k) % 1000000007L) >= 0))
                && new long[41 * 41] instanceof long[] C
                && IntStream.range(0, 41).allMatch(i -> (C[i * 41] = 1) > 0 && IntStream.rangeClosed(1, i).allMatch(j -> (C[i * 41 + j] = (C[(i - 1) * 41 + j - 1] + C[(i - 1) * 41 + j]) % 1000000007L) >= 0))
                && new long[Math.max(1, nA) * 20] instanceof long[] cls
                && IntStream.range(0, nA).allMatch(l -> (Integer) (int) ap[l] instanceof Integer p
                        && IntStream.range(0, p).allMatch(a -> (cls[l * 20 + a] = IntStream.range(0, len).filter(j -> j % p == a).mapToLong(j -> 1L << j).sum()) > 0))
                && new long[(1 << nT) * 41] instanceof long[] RQ
                && IntStream.range(0, 1 << nT).allMatch(q -> IntStream.rangeClosed(0, len).allMatch(k -> (RQ[q * 41 + k] = Bg[k]) >= 0
                        && IntStream.range(0, nT).allMatch(j -> (q >> j & 1) == 1 || (RQ[q * 41 + k] = RQ[q * 41 + k] * (((tp[j] - k) % 1000000007L + 1000000007L) % 1000000007L) % 1000000007L) >= 0)))
                && new long[(1 << nT) * 41 * 41] instanceof long[] Y
                && IntStream.range(0, 1 << nT).allMatch(q -> IntStream.rangeClosed(0, len).allMatch(w -> IntStream.rangeClosed(0, len - w).allMatch(k ->
                        (Y[(q * 41 + w) * 41 + k] = IntStream.rangeClosed(w, len - k).mapToLong(x -> (RQ[q * 41 + x] * C[(len - k - w) * 41 + x - w] % 1000000007L) * (((x - no) & 1) == 0 ? 1 : 1000000006L) % 1000000007L).sum() % 1000000007L) >= 0)))
                && new long[Math.max(1, (int) IntStream.range(0, Math.max(0, nA - 1)).mapToLong(l -> ap[l]).reduce(1, (x, y) -> x * y))] instanceof long[] bufA
                && new long[bufA.length] instanceof long[] bufB
                && new long[1] instanceof long[] acc && new long[2] instanceof long[] ws && new long[41] instanceof long[] hist && new int[2] instanceof int[] sz
                && IntStream.range(0, 1 << nT).allMatch(q -> (Long) IntStream.range(0, nT).filter(j -> (q >> j & 1) == 1).mapToLong(j -> len - tp[j]).reduce(1, (x, y) -> x * y) instanceof Long total
                        && IntStream.range(0, (int) (long) total).allMatch(t -> (ws[0] = ones) >= 0 && (ws[1] = t) >= 0
                                && IntStream.range(0, nT).allMatch(j -> (q >> j & 1) == 0 || ((Long) (ws[1] % (len - tp[j])) instanceof Long d && (ws[0] |= 1L << d | 1L << (d + tp[j])) != 0 && (ws[1] /= (len - tp[j])) >= 0))
                                && (Integer) Long.bitCount(ws[0]) instanceof Integer w
                                && (bufA[0] = 0) == 0 && (sz[0] = 1) > 0
                                && IntStream.range(0, Math.max(0, nA - 1)).allMatch(l -> ((l & 1) == 0 ? bufA : bufB) instanceof long[] cur && ((l & 1) == 0 ? bufB : bufA) instanceof long[] nx
                                        && (Integer) (int) ap[l] instanceof Integer p && (sz[1] = 0) == 0
                                        && IntStream.range(0, sz[0] * p).filter(idx -> (cls[l * 20 + idx % p] & ws[0]) == 0 && (nx[sz[1]++] = cur[idx / p] | cls[l * 20 + idx % p]) < 0).count() >= 0
                                        && (sz[0] = sz[1]) >= 0)
                                && IntStream.range(0, 41).allMatch(k -> (hist[k] = 0) == 0)
                                && (nA == 0 ? (hist[0] = 1) > 0
                                        : (((nA - 1) & 1) == 0 ? bufA : bufB) instanceof long[] cu && (Integer) (int) ap[nA - 1] instanceof Integer pl
                                        && IntStream.range(0, sz[0] * pl).filter(idx -> (cls[(nA - 1) * 20 + idx % pl] & ws[0]) == 0 && (hist[Long.bitCount(cu[idx / pl] | cls[(nA - 1) * 20 + idx % pl])]++) < 0).count() >= 0)
                                && (acc[0] = (acc[0] + IntStream.rangeClosed(0, len).mapToLong(k -> hist[k] * Y[(q * 41 + w) * 41 + k] % 1000000007L).sum()) % 1000000007L) >= 0))
                ? String.valueOf(acc[0] * mult % 1000000007L) : "");
    }
}
