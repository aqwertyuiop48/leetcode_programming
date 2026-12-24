import java.util.*;
import java.util.function.*;
import java.util.stream.*;
public class Main {
public static void main(String[] args) throws Exception {
System.out.print(
new String(System.in.readAllBytes()).trim().split("\\s+") instanceof String[] tk
&& Integer.valueOf(tk[0]) instanceof Integer R
&& Integer.valueOf(tk[1]) instanceof Integer C
&& tk[2].getBytes() instanceof byte[] S
&& Integer.valueOf(R + C) instanceof Integer N
&& Integer.valueOf(C + 1) instanceof Integer L
&& Integer.valueOf(C + 2) instanceof Integer W
&& new long[31 * 31] instanceof long[] bn
&& IntStream.range(0, 31).allMatch(n -> IntStream.range(0, n + 1).allMatch(k -> (bn[n * 31 + k] = (k == 0 || k == n) ? 1L : bn[(n - 1) * 31 + k - 1] + bn[(n - 1) * 31 + k]) > 0))
&& new long[W * W] instanceof long[] wA
&& new long[W * W] instanceof long[] wB
&& IntStream.range(0, W * W).allMatch(i -> (wA[i] = bn[(i / W + R - 1) * 31 + R - 1] * bn[(i % W + R - 1) * 31 + R]) >= 0 && (wB[i] = -bn[(i % W + R - 1) * 31 + R - 1] * bn[(i / W + R - 1) * 31 + R]) <= 0)
&& new long[(N + 1) * (N + 1)] instanceof long[] g
&& IntStream.range(0, (N + 1) * (N + 1)).allMatch(i -> (Integer.valueOf(i / (N + 1)) instanceof Integer a && Integer.valueOf(i % (N + 1)) instanceof Integer b)
      && (g[i] = (a <= R - 1 || b <= R - 1)
           ? (a == 0 && b == 0 ? 1L : 0L) + (a > 0 && S[a - 1 + b] != 'B' ? g[i - (N + 1)] : 0L) + (b > 0 && S[a + b - 1] != 'A' ? g[i - 1] : 0L)
           : 0L) >= 0)
&& IntStream.rangeClosed(0, 2 * L).mapToLong(e -> e < 1 ? 0L
      : e <= L ? (S[R - 1 + e + R - 1] != 'B' ? g[(R - 1) * (N + 1) + e + R - 1] : 0L)
      : (S[e - L + R - 1 + R - 1] != 'A' ? g[(e - L + R - 1) * (N + 1) + R - 1] : 0L)).toArray() instanceof long[] ew
&& (IntFunction<long[][]>) (eid ->
   new long[][][]{IntStream.range(0, L + 2).mapToObj(i -> new long[0]).toArray(long[][]::new)} instanceof long[][][] cur
   && IntStream.rangeClosed(1, L).allMatch(d -> (cur[0] = IntStream.range(0, L + 2).mapToObj(x ->
        (Integer.valueOf(d + 1 - x) instanceof Integer y && x >= 1 && x <= L && y >= 1 && y <= L)
        ? LongStream.concat(
            LongStream.concat(
              Arrays.stream(cur[0][x]).map(v -> (v + 2 * wB[x * W + y - 1]) & (S[d + 2 * R - 2] != 'A' ? -1L : -2L)),
              Arrays.stream(cur[0][x - 1]).map(v -> (v + 2 * wA[(x - 1) * W + y]) & (S[d + 2 * R - 2] != 'B' ? -1L : -2L))),
            LongStream.concat(
              (x == 1 && d <= L && eid == d) ? LongStream.of(2 * wA[d] + (ew[eid] > 0 ? 1L : 0L)) : LongStream.empty(),
              (x == d && d <= L && eid == L + d) ? LongStream.of(2 * wB[d * W] + (ew[eid] > 0 ? 1L : 0L)) : LongStream.empty())).toArray()
        : new long[0]).toArray(long[][]::new)) != null)
   ? (Arrays.stream(cur[0]).map(q -> Arrays.stream(q).sorted().toArray()).toArray(long[][]::new)) : null) instanceof IntFunction<long[][]> fwd
&& new long[][][]{IntStream.range(0, L + 2).mapToObj(i -> new long[0]).toArray(long[][]::new)} instanceof long[][][] bc
&& (bc[0][L] = new long[]{1}) != null
&& IntStream.range(0, L - 1).allMatch(t -> (bc[0] = IntStream.range(0, L + 2).mapToObj(x ->
        (Integer.valueOf(2 * L - t - 1 - x) instanceof Integer y && x >= 1 && x <= L && y >= 1 && y <= L)
        ? LongStream.concat(
            Arrays.stream(bc[0][x + 1]).map(v -> (v + 2 * wA[x * W + y]) & (S[x + y + 2 * R - 2] != 'B' ? -1L : -2L)),
            Arrays.stream(bc[0][x]).map(v -> (v + 2 * wB[x * W + y]) & (S[x + y + 2 * R - 2] != 'A' ? -1L : -2L))).toArray()
        : new long[0]).toArray(long[][]::new)) != null)
&& Arrays.stream(bc[0]).map(q -> Arrays.stream(q).sorted().toArray()).toArray(long[][]::new) instanceof long[][] BK
&& IntStream.rangeClosed(0, 2 * L).mapToObj(e -> e < 1 ? new long[0][] : fwd.apply(e)).toArray(long[][][]::new) instanceof long[][][] FE
&& new long[]{Long.MAX_VALUE} instanceof long[] mn
&& IntStream.rangeClosed(1, 2 * L).allMatch(e -> IntStream.rangeClosed(1, L).allMatch(x ->
     (FE[e][x] instanceof long[] f && BK[x] instanceof long[] b
      && new int[]{0, f.length == 0 ? -1 : Math.min(b.length - 1, Integer.valueOf(Arrays.binarySearch(b, -2 * (f[0] >> 1))) instanceof Integer q ? (q >= 0 ? q : -q - 1) : 0)} instanceof int[] p
      && IntStream.range(0, f.length + b.length).anyMatch(t -> p[0] >= f.length || p[1] < 0
           || ((mn[0] = Math.min(mn[0], Math.abs((f[p[0]] >> 1) + (b[p[1]] >> 1)))) < 0 || ((f[p[0]] >> 1) + (b[p[1]] >> 1) > 0 ? p[1]-- : p[0]++) < -1))) || true))
&& IntStream.range(0, L + 2).mapToObj(x -> Arrays.stream(BK[x]).filter(k -> (k & 1) == 1).map(k -> k >> 1).toArray()).toArray(long[][]::new) instanceof long[][] SB
&& IntStream.range(0, L + 2).mapToObj(x -> IntStream.range(0, SB[x].length).filter(i -> i == 0 || SB[x][i] != SB[x][i - 1]).toArray()).toArray(int[][]::new) instanceof int[][] ST
&& IntStream.range(0, L + 2).mapToObj(x -> IntStream.of(ST[x]).mapToLong(i -> SB[x][i]).toArray()).toArray(long[][]::new) instanceof long[][] U
&& IntStream.range(0, L + 2).mapToObj(x -> IntStream.range(0, ST[x].length).mapToLong(k -> (k + 1 < ST[x].length ? ST[x][k + 1] : SB[x].length) - ST[x][k]).toArray()).toArray(long[][]::new) instanceof long[][] CN
? IntStream.rangeClosed(1, 2 * L).mapToLong(e -> ew[e] <= 0 ? 0L : ew[e] *
    IntStream.rangeClosed(1, L).mapToLong(x -> Arrays.stream(FE[e][x]).filter(k -> (k & 1) == 1).map(k -> k >> 1).toArray() instanceof long[] f
        ? LongStream.of(mn[0], -mn[0]).distinct().map(T ->
            new int[]{0, f.length == 0 ? -1 : Integer.valueOf(Arrays.binarySearch(U[x], T - f[0])) instanceof Integer q ? (q >= 0 ? q : -q - 2) : -1} instanceof int[] p && new long[]{0} instanceof long[] acc
            && (IntStream.range(0, f.length + U[x].length).anyMatch(t -> p[0] >= f.length || p[1] < 0
                  || (U[x][p[1]] > T - f[p[0]] ? p[1]-- : ((U[x][p[1]] == T - f[p[0]] ? (acc[0] += CN[x][p[1]]) : 0L) + p[0]++)) < -1) || true)
            ? acc[0] : 0L).sum()
        : 0L).sum()).sum()
: "");
}
}
