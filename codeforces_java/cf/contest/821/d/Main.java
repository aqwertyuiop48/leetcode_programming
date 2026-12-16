import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(new StringTokenizer(new String(System.in.readAllBytes())) instanceof StringTokenizer tk && (Integer) Integer.parseInt(tk.nextToken()) instanceof Integer n && (Integer) Integer.parseInt(tk.nextToken()) instanceof Integer m && (Integer) Integer.parseInt(tk.nextToken()) instanceof Integer k
                && (Long) (m + 3L) instanceof Long W
                && IntStream.range(0, k).mapToLong(i -> Long.parseLong(tk.nextToken()) * W + Long.parseLong(tk.nextToken())).sorted().toArray() instanceof long[] lit
                && (Integer) Arrays.binarySearch(lit, n * W + m) instanceof Integer fnd
                && LongStream.concat(Arrays.stream(lit), fnd >= 0 ? LongStream.empty() : LongStream.of((n + 1) * W + m + 1)).sorted().toArray() instanceof long[] ks
                && (Integer) ks.length instanceof Integer K
                && IntStream.range(0, K).map(i -> (int) (ks[i] / W)).toArray() instanceof int[] R && IntStream.range(0, K).map(i -> (int) (ks[i] % W)).toArray() instanceof int[] C
                && new int[n + 6] instanceof int[] rs && new int[m + 6] instanceof int[] cs
                && IntStream.range(0, K).allMatch(i -> ++rs[R[i] + 1] > 0 && ++cs[C[i] + 1] > 0)
                && IntStream.range(1, n + 6).allMatch(i -> (rs[i] += rs[i - 1]) >= 0) && IntStream.range(1, m + 6).allMatch(i -> (cs[i] += cs[i - 1]) >= 0)
                && IntStream.range(0, K).mapToLong(i -> (((long) C[i] * (n + 5) + R[i]) << 20) | i).sorted().mapToInt(x -> (int) (x & 1048575)).toArray() instanceof int[] co
                && (Integer) (K + n + m + 10) instanceof Integer V && IntStream.range(0, V).map(i -> 1000000000).toArray() instanceof int[] dist
                && (Integer) (20 * K + 4 * (n + m) + 100) instanceof Integer P && new int[2 * P] instanceof int[] dq && new int[]{P, P + 1, 0} instanceof int[] hh
                && (dist[Arrays.binarySearch(ks, W + 1)] = 0) == 0 && (dq[P] = Arrays.binarySearch(ks, W + 1)) >= 0
                && ((IntBinaryOperator) (v, w) -> v >= 0 && dist[hh[2]] + w < dist[v] ? (dist[v] = dist[hh[2]] + w) * 0 + (w == 0 ? (dq[--hh[0]] = v) : (dq[hh[1]++] = v)) * 0 : 0) instanceof IntBinaryOperator relax
                && IntStream.range(0, Integer.MAX_VALUE).anyMatch(z -> hh[0] == hh[1] || ((hh[2] = dq[hh[0]++]) < 0 || (Integer) hh[2] instanceof Integer u && (u < K
                        ? IntStream.range(0, 10).allMatch(e -> relax.applyAsInt(e < 4 ? Arrays.binarySearch(ks, ks[u] + (e == 0 ? -1 : e == 1 ? 1 : e == 2 ? -W : W)) : e < 7 ? (R[u] + e - 5 >= 0 ? K + R[u] + e - 5 : -1) : (C[u] + e - 8 >= 0 ? K + n + 4 + C[u] + e - 8 : -1), e < 4 ? 0 : 1) == 0)
                        : u < K + n + 4
                        ? IntStream.range(rs[Math.max(u - K - 1, 0)], rs[Math.min(u - K + 2, n + 4)]).allMatch(p -> relax.applyAsInt(p, 0) == 0)
                        : IntStream.range(cs[Math.max(u - K - n - 4 - 1, 0)], cs[Math.min(u - K - n - 4 + 2, m + 4)]).allMatch(p -> relax.applyAsInt(co[p], 0) == 0)) && false))
                && (Integer) dist[Arrays.binarySearch(ks, fnd >= 0 ? n * W + m : (n + 1) * W + m + 1)] instanceof Integer res
                ? (res >= 1000000000 ? -1 : res) : "");
    }
}
