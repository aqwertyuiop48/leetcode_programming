import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw
            && Long.valueOf(IntStream.range(0, raw.length).filter(i -> raw[i] > 44 && (i == 0 || raw[i - 1] < 45)).count() + 1) instanceof Long tc
            && new long[tc.intValue() + 1] instanceof long[] t && new long[4] instanceof long[] st
            && IntStream.range(0, raw.length + 1).filter(i -> Integer.valueOf(i < raw.length ? raw[i] : 32) instanceof Integer c
                && (c > 47 ? (st[0] = st[0] * 10 + c - 48) + (st[1] = 1) : c == 45 ? (st[2] = 1) : st[1] == 1 ? (t[(int) st[3]++] = st[2] == 1 ? -st[0] : st[0]) + (st[0] = 0) + (st[1] = 0) + (st[2] = 0) : 0) < 0).count() >= 0
            && Integer.valueOf((int) t[0]) instanceof Integer n && Integer.valueOf((int) t[1]) instanceof Integer m
            && Integer.valueOf(256) instanceof Integer S && Integer.valueOf((n + S - 1) / S) instanceof Integer nb
            && Integer.valueOf(IntStream.range(0, n).map(i -> (int) t[2 + i]).max().getAsInt()) instanceof Integer V && Integer.valueOf(V + 1) instanceof Integer V1
            && new int[n] instanceof int[] av && new int[n] instanceof int[] par && new int[n] instanceof int[] rvv
            && new int[nb * V1] instanceof int[] cr && new int[nb] instanceof int[] ep && new int[nb] instanceof int[] sub && new int[nb] instanceof int[] mx
            && IntStream.range(0, n).filter(i -> (av[i] = (int) t[2 + i]) < 0).count() >= 0
            && new int[8] instanceof int[] ar && new java.util.function.IntUnaryOperator[4] instanceof java.util.function.IntUnaryOperator[] fn
            && (fn[0] = g -> par[g] == g ? g : par[par[g]] == par[g] ? par[g] : (par[g] = fn[0].applyAsInt(par[g]))) != null
            && (fn[1] = b -> (sub[b] = 0) + (mx[b] = 0) >= 0
                && (ep[b] == 8191 ? IntStream.range(b * V1, (b + 1) * V1).filter(i -> (cr[i] = 0) < 0).count() >= 0 && (ep[b] = 1) > 0 : (ep[b] += 1) > 0)
                && IntStream.range(b * S, Math.min(n, b * S + S)).reduce(0, (acc, g) -> acc + ((cr[b * V1 + av[g]] >>> 19) != ep[b]
                    ? (cr[b * V1 + av[g]] = (ep[b] << 19) | 512 | (g - b * S)) + (par[g] = g) + (rvv[g] = av[g])
                    : (cr[b * V1 + av[g]] += 512) * 0 + (par[g] = b * S + (cr[b * V1 + av[g]] & 511))) * 0 + (mx[b] = Math.max(mx[b], av[g])) * 0) >= 0 ? 0 : 0) != null
            && (fn[2] = b -> IntStream.range(b * S, Math.min(n, b * S + S)).reduce(0, (acc, g) -> acc + ((ar[3] = rvv[par[g] == g ? g : par[par[g]] == par[g] ? par[g] : fn[0].applyAsInt(g)] - sub[b]) * 0
                    + (av[g] = g >= ar[0] && g <= ar[1] && ar[3] > ar[2] ? ar[3] - ar[2] : ar[3]) * 0)) >= 0 ? 0 : 0) != null
            && new java.util.function.IntBinaryOperator[3] instanceof java.util.function.IntBinaryOperator[] bf
            && new int[8] instanceof int[] cb
            && (bf[0] = (u, w) -> (cr[cb[0] + u] >>> 19) == ep[cb[3]]
                ? (((cr[cb[0] + w] >>> 19) != ep[cb[3]]
                    ? (cr[cb[0] + w] = (ep[cb[3]] << 19) | (cr[cb[0] + u] & 524287)) + (rvv[cb[1] + (cr[cb[0] + u] & 511)] = w)
                    : ((cr[cb[0] + u] >> 9) & 1023) <= ((cr[cb[0] + w] >> 9) & 1023) ? (par[cb[1] + (cr[cb[0] + u] & 511)] = cb[1] + (cr[cb[0] + w] & 511)) + (cr[cb[0] + w] += (cr[cb[0] + u] & 523776))
                    : (par[cb[1] + (cr[cb[0] + w] & 511)] = cb[1] + (cr[cb[0] + u] & 511)) + (rvv[cb[1] + (cr[cb[0] + u] & 511)] = w) + (cr[cb[0] + w] = (ep[cb[3]] << 19) | ((cr[cb[0] + u] & 523776) + (cr[cb[0] + w] & 523776)) | (cr[cb[0] + u] & 511))))
                    + (cr[cb[0] + u] = 0) : 0) != null
            && (bf[2] = (a, d) -> (cb[4] = a) >= 0 && cb[5] >= 0
                ? (cb[5] <= 3 ? (cb[5] > 0 ? bf[0].applyAsInt(sub[cb[3]] + a, sub[cb[3]] + a + d) : 0) + (cb[5] > 1 ? bf[0].applyAsInt(sub[cb[3]] + a + 1, sub[cb[3]] + a + 1 + d) : 0) + (cb[5] > 2 ? bf[0].applyAsInt(sub[cb[3]] + a + 2, sub[cb[3]] + a + 2 + d) : 0)
                    : IntStream.range(0, cb[5]).reduce(0, (acc, v) -> acc + bf[0].applyAsInt(sub[cb[3]] + cb[4] + v, sub[cb[3]] + cb[4] + v + d) * 0)) : 0) != null
            && (bf[1] = (b, x) -> mx[b] - sub[b] <= x ? 0
                : (cb[0] = b * V1) + (cb[1] = b * S) + (cb[3] = b) >= 0 && 2 * x >= mx[b] - sub[b]
                    ? (cb[5] = mx[b] - sub[b] - x) + bf[2].applyAsInt(x + 1, -x) * 0 + (mx[b] = x + sub[b]) * 0
                    : (cb[5] = x) + bf[2].applyAsInt(1, x) * 0 + (sub[b] += x) * 0) != null
            && IntStream.range(0, nb).filter(b -> fn[1].applyAsInt(b) < 0).count() >= 0
            && new java.util.function.IntBinaryOperator[2] instanceof java.util.function.IntBinaryOperator[] pf
            && (pf[0] = (lo, hi) -> (lo == lo / S * S && hi == Math.min(n, (lo / S + 1) * S) - 1 ? bf[1].applyAsInt(lo / S, ar[2]) >= 0
                    : mx[lo / S] - sub[lo / S] <= ar[2] || ((ar[0] = lo) + (ar[1] = hi) >= 0 && fn[2].applyAsInt(lo / S) >= 0 && fn[1].applyAsInt(lo / S) >= 0)) ? 0 : 0) != null
            && (pf[1] = (lo, hi) -> lo == lo / S * S && hi == Math.min(n, (lo / S + 1) * S) - 1
                    ? (sub[lo / S] + ar[2] <= V && (cr[lo / S * V1 + sub[lo / S] + ar[2]] >>> 19) == ep[lo / S] ? (cr[lo / S * V1 + sub[lo / S] + ar[2]] >> 9) & 1023 : 0)
                    : IntStream.rangeClosed(lo, hi).reduce(0, (acc, g) -> acc + (rvv[fn[0].applyAsInt(g)] - sub[lo / S] == ar[2] ? 1 : 0))) != null
            && new StringBuilder() instanceof StringBuilder sb
            && IntStream.range(0, m).filter(i -> Integer.valueOf((int) t[2 + n + 4 * i]) instanceof Integer op && Integer.valueOf((int) t[3 + n + 4 * i] - 1) instanceof Integer l
                && Integer.valueOf((int) t[4 + n + 4 * i] - 1) instanceof Integer r && (ar[2] = (int) t[5 + n + 4 * i]) > 0
                && (l / S == r / S ? (op == 1 ? pf[0].applyAsInt(l, r) >= 0 : sb.append(pf[1].applyAsInt(l, r)).append('\n').length() > 0)
                    : (op == 1
                        ? pf[0].applyAsInt(l, (l / S + 1) * S - 1) + pf[0].applyAsInt(r / S * S, r) >= 0
                            && IntStream.range(l / S + 1, r / S).reduce(0, (acc, b) -> acc + bf[1].applyAsInt(b, ar[2])) >= 0
                        : sb.append(pf[1].applyAsInt(l, (l / S + 1) * S - 1) + pf[1].applyAsInt(r / S * S, r) + IntStream.range(l / S + 1, r / S).reduce(0, (acc, b) -> acc + (sub[b] + ar[2] <= V && (cr[b * V1 + sub[b] + ar[2]] >>> 19) == ep[b] ? (cr[b * V1 + sub[b] + ar[2]] >> 9) & 1023 : 0))).append('\n').length() > 0))
                && false).count() >= 0
            ? sb : "");
    }
}
