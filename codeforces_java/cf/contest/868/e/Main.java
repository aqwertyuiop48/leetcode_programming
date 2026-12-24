import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(Arrays.stream(new String(System.in.readAllBytes()).trim().split("\\s+")).mapToInt(Integer::parseInt).toArray() instanceof int[] v
            && Integer.valueOf(v[0]) instanceof Integer n
            && Integer.valueOf(2 * (n - 1)) instanceof Integer E
            && Integer.valueOf(v[3 * n - 2]) instanceof Integer s
            && Integer.valueOf(v[3 * n - 1]) instanceof Integer m
            && Integer.valueOf(m + 1) instanceof Integer M1
            && Long.valueOf(Long.MAX_VALUE / 4) instanceof Long INF
            && IntStream.range(0, E).map(e -> v[1 + 3 * (e >> 1) + (e & 1)] - 1).toArray() instanceof int[] tail
            && IntStream.range(0, E).map(e -> v[1 + 3 * (e >> 1) + 1 - (e & 1)] - 1).toArray() instanceof int[] head
            && IntStream.range(0, E).mapToLong(e -> v[1 + 3 * (e >> 1) + 2]).toArray() instanceof long[] wt
            && new long[E] instanceof long[] mask
            && IntStream.range(0, 60).filter(r -> IntStream.range(0, E).filter(e ->
                (mask[e] = (1L << head[e]) | IntStream.range(0, E).filter(f -> tail[f] == head[e] && f != (e ^ 1)).mapToLong(f -> mask[f]).reduce(0L, (x, y) -> x | y)) >= 0).count() >= 0).count() >= 0
            && IntStream.range(0, n).map(i -> i == 0 ? 0 : 1000).toArray() instanceof int[] dist
            && IntStream.range(0, 60).filter(r -> IntStream.range(0, E).filter(e -> (dist[head[e]] = Math.min(dist[head[e]], dist[tail[e]] + 1)) > -1).count() >= 0).count() >= 0
            && IntStream.range(0, n).map(u -> u == 0 ? -1 : IntStream.range(0, E).filter(e -> head[e] == u && dist[tail[e]] == dist[u] - 1).findFirst().getAsInt()).toArray() instanceof int[] de
            && IntStream.range(0, n).boxed().sorted(Comparator.comparingInt(x -> dist[x])).mapToInt(x -> x).toArray() instanceof int[] ordV
            && new long[E * M1 * M1] instanceof long[] dp
            && IntStream.rangeClosed(1, m).filter(all ->
                IntStream.range(0, E).filter(e -> (dp[(e * M1 + all) * M1] = INF) > 0).count() >= 0
                && IntStream.rangeClosed(0, all).map(i -> all - i).flatMap(t -> IntStream.rangeClosed(0, t).map(x -> t * 64 + x)).toArray() instanceof int[] code
                && ((ToIntBiFunction<long[], Integer>) (arr, g) -> new int[]{(g * M1 + all) * M1} instanceof int[] bs
                    ? IntStream.range(0, code.length).reduce(0, (acc, i) -> (arr[code[i] >> 6] = Math.max(arr[code[i] >> 6], Math.min(arr[(code[i] >> 6) - (code[i] & 63)], dp[bs[0] + (code[i] & 63)]))) > Long.MIN_VALUE ? 0 : 1) : 1) instanceof ToIntBiFunction<long[], Integer> conv
                && ((Predicate<long[]>) arr -> IntStream.rangeClosed(1, all).filter(t -> (arr[t] = -INF) < 0).count() >= 0 && (arr[0] = INF) > 0) instanceof Predicate<long[]> ident
                && ((IntPredicate) e -> IntStream.rangeClosed(1, all).filter(c -> (dp[(e * M1 + all) * M1 + c] = wt[e] + (c == all ? 0 : dp[((e ^ 1) * M1 + all - c) * M1 + all - c])) > 0).count() >= 0) instanceof IntPredicate leaf
                && IntStream.range(0, n).map(k -> ordV[n - 1 - k]).filter(u -> u == 0
                    || Integer.valueOf(de[u]) instanceof Integer e
                    && IntStream.range(0, E).filter(f -> tail[f] == u && f != (e ^ 1)).toArray() instanceof int[] ch
                    && (ch.length == 0 ? leaf.test(e)
                        : new long[all + 1] instanceof long[] fa
                            && ident.test(fa)
                            && Arrays.stream(ch).filter(g -> conv.applyAsInt(fa, g) == 0).count() >= 0
                            && IntStream.rangeClosed(1, all).filter(c -> (dp[(e * M1 + all) * M1 + c] = wt[e] + fa[c]) > 0).count() >= 0)).count() >= 0
                && IntStream.range(0, n).map(k -> ordV[k]).filter(p ->
                    IntStream.range(0, E).filter(g -> tail[g] == p).toArray() instanceof int[] items
                    && Integer.valueOf(items.length) instanceof Integer d
                    && Integer.valueOf(p == 0 ? -1 : de[p] ^ 1) instanceof Integer pit
                    && (d == 1 ? (items[0] == pit || leaf.test(items[0] ^ 1))
                        : new long[d + 1][] instanceof long[][] pre
                            && new long[d + 1][] instanceof long[][] suf
                            && (pre[0] = new long[all + 1]) != null
                            && (suf[d] = new long[all + 1]) != null
                            && ident.test(pre[0])
                            && ident.test(suf[d])
                            && IntStream.range(0, d).filter(i -> (pre[i + 1] = pre[i].clone()) != null && conv.applyAsInt(pre[i + 1], items[i]) == 0).count() >= 0
                            && IntStream.range(0, d).map(k -> d - 1 - k).filter(i -> (suf[i] = suf[i + 1].clone()) != null && conv.applyAsInt(suf[i], items[i]) == 0).count() >= 0
                            && IntStream.range(0, d).filter(i -> items[i] == pit || IntStream.rangeClosed(1, all).filter(c -> (dp[((items[i] ^ 1) * M1 + all) * M1 + c] = wt[items[i] ^ 1] + IntStream.rangeClosed(0, c).mapToLong(a -> Math.min(pre[i][a], suf[i + 1][c - a])).max().getAsLong()) > 0).count() >= 0).count() >= 0)).count() >= 0).count() >= 0
            && IntStream.range(0, m).map(k -> v[3 * n + k] - 1).toArray() instanceof int[] pos
            && IntStream.range(0, E).filter(e -> tail[e] == s - 1).toArray() instanceof int[] first
            && Arrays.stream(first).map(e -> (int) Arrays.stream(pos).filter(p -> ((mask[e] >> p) & 1) == 1).count()).toArray() instanceof int[] cnt
            && Integer.valueOf(Arrays.stream(cnt).sum()) instanceof Integer tot
            ? String.valueOf(tot == 0 ? 0L : IntStream.range(0, first.length).filter(i -> cnt[i] > 0).mapToLong(i -> dp[(first[i] * M1 + tot) * M1 + cnt[i]]).min().getAsLong())
            : "");
    }
}
