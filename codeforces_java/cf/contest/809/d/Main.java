import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0
                        : ps[2] == 1 && ((o[ps[0]++] = ps[1]) | (ps[1] = 0) | (ps[2] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && new int[n + 2] instanceof int[] key && new int[n + 2] instanceof int[] lz && new int[n + 2] instanceof int[] lc && new int[n + 2] instanceof int[] rc
                && new Random(7).ints(n + 2).toArray() instanceof int[] pri && new int[8] instanceof int[] h && new int[8] instanceof int[] st && new int[8] instanceof int[] g && new int[8] instanceof int[] sv
                && ((IntPredicate) (x -> lz[x] == 0 || (lc[x] == 0 || (key[lc[x]] += lz[x]) > 0 && (lz[lc[x]] += lz[x]) > 0) && (rc[x] == 0 || (key[rc[x]] += lz[x]) > 0 && (lz[rc[x]] += lz[x]) > 0) && (lz[x] = 0) == 0)) instanceof IntPredicate push
                && ((IntPredicate) (x -> g[3] == 0 ? (g[2] = x) >= 0 : g[4] == 1 ? (rc[g[3]] = x) >= 0 : (lc[g[3]] = x) >= 0)) instanceof IntPredicate attach
                && ((IntBinaryOperator) ((t, v) -> (st[0] = t) >= 0 && (st[1] = 0) == 0 && (st[2] = 0) == 0 && (h[0] = 0) == 0 && (h[1] = 0) == 0
                        && IntStream.range(0, Integer.MAX_VALUE).anyMatch(z -> st[0] == 0 || push.test(st[0]) && (key[st[0]] < v
                                ? (st[1] == 0 ? (h[0] = st[0]) > 0 : (rc[st[1]] = st[0]) > 0) && (st[1] = st[0]) > 0 && (st[0] = rc[st[0]]) >= 0
                                : (st[2] == 0 ? (h[1] = st[0]) > 0 : (lc[st[2]] = st[0]) > 0) && (st[2] = st[0]) > 0 && (st[0] = lc[st[0]]) >= 0) && false)
                        && (st[1] == 0 || (rc[st[1]] = 0) == 0) && (st[2] == 0 || (lc[st[2]] = 0) == 0) ? 1 : 0)) instanceof IntBinaryOperator split
                && ((IntBinaryOperator) ((a, b) -> (g[0] = a) >= 0 && (g[1] = b) >= 0 && (g[2] = 0) == 0 && (g[3] = 0) == 0 && (g[4] = 0) == 0
                        && IntStream.range(0, Integer.MAX_VALUE).anyMatch(z -> g[0] == 0 || g[1] == 0
                                ? attach.test(g[0] == 0 ? g[1] : g[0])
                                : (pri[g[0]] > pri[g[1]] ? push.test(g[0]) && attach.test(g[0]) && (g[3] = g[0]) > 0 && (g[4] = 1) > 0 && (g[0] = rc[g[0]]) >= 0
                                        : push.test(g[1]) && attach.test(g[1]) && (g[3] = g[1]) > 0 && (g[4] = 0) == 0 && (g[1] = lc[g[1]]) >= 0) && false)
                        ? g[2] : -1)) instanceof IntBinaryOperator merge
                && IntStream.rangeClosed(1, n).allMatch(i -> (key[i] = o[2 * i - 1]) > 0 && split.applyAsInt(sv[2], o[2 * i - 1]) == 1 && (sv[0] = h[0]) >= 0 && split.applyAsInt(h[1], o[2 * i]) == 1
                        && (sv[4] = h[0]) >= 0 && (sv[1] = h[1]) >= 0 && (sv[4] == 0 || ++key[sv[4]] > 0 && ++lz[sv[4]] > 0)
                        && (sv[1] == 0 || (st[3] = sv[1]) > 0 && (st[4] = 0) == 0
                                && IntStream.range(0, Integer.MAX_VALUE).anyMatch(z -> push.test(st[3]) && (lc[st[3]] == 0
                                        ? (st[4] == 0 ? (sv[1] = rc[st[3]]) >= 0 : (lc[st[4]] = rc[st[3]]) >= 0) && sv[3]-- >= 0
                                        : (st[4] = st[3]) > 0 && (st[3] = lc[st[3]]) > 0 && false))
                                && true)
                        && sv[3]++ >= 0 && (sv[2] = merge.applyAsInt(merge.applyAsInt(merge.applyAsInt(sv[0], i), sv[4]), sv[1])) >= 0)
                ? sv[3] : "");
    }
}
