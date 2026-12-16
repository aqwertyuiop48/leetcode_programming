import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] ts && new int[raw.length / 2 + 8] instanceof int[] te && new int[2] instanceof int[] pc
                && IntStream.rangeClosed(0, raw.length).allMatch(i -> ((i < raw.length && raw[i] > 32) ? (i == 0 || raw[i - 1] <= 32) && (ts[pc[0]] = i) >= 0 : i > 0 && raw[i - 1] > 32 && (te[pc[0]++] = i) >= 0) || true)
                && ((IntUnaryOperator) (k -> IntStream.range(ts[k], te[k]).reduce(0, (a, i) -> a * 10 + raw[i] - 48))) instanceof IntUnaryOperator num
                && (Integer) (te[0] - ts[0]) instanceof Integer n && (Integer) num.applyAsInt(1) instanceof Integer q
                && ((IntUnaryOperator) (c -> c == 'A' ? 0 : c == 'T' ? 1 : c == 'G' ? 2 : 3)) instanceof IntUnaryOperator cc
                && new int[n + 1] instanceof int[] s && IntStream.range(0, n).allMatch(i -> (s[i + 1] = cc.applyAsInt(raw[ts[0] + i])) >= 0)
                && new int[12] instanceof int[] bl && IntStream.rangeClosed(1, 10).allMatch(l -> (bl[l + 1] = bl[l] + 4 * l * (n / l + 2)) > 0)
                && new int[bl[11] + 4] instanceof int[] bit && new int[16] instanceof int[] w
                && ((IntPredicate) (len -> (w[3] = bl[len] + ((w[0] % len) * 4 + w[1]) * (n / len + 2)) >= 0 && (w[4] = w[0] / len + 1) > 0
                        && IntStream.range(0, 18).anyMatch(z -> !(w[4] <= n / len + 1 && (bit[w[3] + w[4]] += w[2]) > Integer.MIN_VALUE && (w[4] += w[4] & -w[4]) > 0)) || true)) instanceof IntPredicate add
                && ((IntUnaryOperator) (p -> (w[5] = 0) == 0 && (w[6] = p >= w[9] ? (p - w[9]) / w[8] + 1 : 0) >= 0 && (w[7] = bl[w[8]] + (w[9] * 4 + w[10]) * (n / w[8] + 2)) >= 0
                        && IntStream.range(0, 18).anyMatch(z -> !(w[6] > 0 && (w[5] += bit[w[7] + w[6]]) >= 0 && (w[6] -= w[6] & -w[6]) >= 0)) ? w[5] : -1)) instanceof IntUnaryOperator qry
                && IntStream.range(0, 10 * n).allMatch(z -> (Integer) (z / 10 + 1) instanceof Integer i && (Integer) (z % 10 + 1) instanceof Integer len
                        && (bit[bl[len] + ((i % len) * 4 + s[i]) * (n / len + 2) + i / len + 1] = 1) > 0)
                && IntStream.rangeClosed(1, 10).allMatch(len -> IntStream.range(0, len * 4).allMatch(b -> (Integer) (bl[len] + b * (n / len + 2)) instanceof Integer st
                        && IntStream.rangeClosed(1, n / len + 1).allMatch(k -> k + (k & -k) > n / len + 1 || (bit[st + k + (k & -k)] += bit[st + k]) >= 0)))
                && new StringBuilder() instanceof StringBuilder sb && new int[]{2} instanceof int[] cur
                && IntStream.range(0, q).allMatch(qi -> num.applyAsInt(cur[0]) == 1
                        ? (Integer) num.applyAsInt(cur[0] + 1) instanceof Integer x && (Integer) cc.applyAsInt(raw[ts[cur[0] + 2]]) instanceof Integer nc
                                && (nc == s[x] || (w[0] = x) > 0 && (w[1] = s[x]) >= 0 && (w[2] = -1) < 0 && IntStream.rangeClosed(1, 10).allMatch(add)
                                        && (w[1] = nc) >= 0 && (w[2] = 1) > 0 && IntStream.rangeClosed(1, 10).allMatch(add) && (s[x] = nc) >= 0)
                                && (cur[0] += 3) > 0
                        : (Integer) num.applyAsInt(cur[0] + 1) instanceof Integer l && (Integer) num.applyAsInt(cur[0] + 2) instanceof Integer r
                                && (Integer) (ts[cur[0] + 3]) instanceof Integer es && (Integer) (te[cur[0] + 3] - es) instanceof Integer m
                                && (w[8] = m) > 0
                                && sb.append(IntStream.range(0, m).map(j -> (w[9] = (l + j) % m) >= 0 && (w[10] = cc.applyAsInt(raw[es + j])) >= 0 ? qry.applyAsInt(r) - qry.applyAsInt(l - 1) : 0).sum()).append('\n') != null
                                && (cur[0] += 4) > 0)
                ? sb.toString() : "");
    }
}
