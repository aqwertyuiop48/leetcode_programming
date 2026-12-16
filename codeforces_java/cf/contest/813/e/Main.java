import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : x == 45 ? (ps[3] = 1) < 0 : ps[2] == 1 && ((o[ps[0]++] = ps[3] == 1 ? -ps[1] : ps[1]) | (ps[1] = 0) | (ps[2] = 0) | (ps[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && (Integer) o[1] instanceof Integer k && (Integer) o[n + 2] instanceof Integer qn
                && IntStream.rangeClosed(1, n).mapToLong(i -> ((long) o[1 + i] << 20) | i).sorted().toArray() instanceof long[] ks
                && new int[n + 1] instanceof int[] p && new int[2] instanceof int[] g
                && IntStream.range(0, n).allMatch(t -> (g[0] = t > 0 && (ks[t - 1] >> 20) == (ks[t] >> 20) ? g[0] : t) >= 0
                        && (p[(int) (ks[t] & 1048575)] = t - k >= g[0] ? (int) (ks[t - k] & 1048575) : 0) >= 0)
                && (Integer) (n * 19 + 20) instanceof Integer NN
                && new int[NN] instanceof int[] L && new int[NN] instanceof int[] R && new int[NN] instanceof int[] C && new int[n + 1] instanceof int[] rt && new int[3] instanceof int[] w && new int[1] instanceof int[] cn
                && IntStream.rangeClosed(1, n).allMatch(i -> (rt[i] = ++cn[0]) > 0 && (w[0] = rt[i]) > 0 && (w[1] = rt[i - 1]) >= 0
                        && IntStream.range(0, 18).allMatch(s -> (C[w[0]] = C[w[1]] + 1) > 0 && (s == 17 || (((p[i] >> (16 - s)) & 1) == 0
                                ? (R[w[0]] = R[w[1]]) >= 0 && (L[w[0]] = ++cn[0]) > 0 && (w[1] = L[w[1]]) >= 0 && (w[0] = L[w[0]]) > 0
                                : (L[w[0]] = L[w[1]]) >= 0 && (R[w[0]] = ++cn[0]) > 0 && (w[1] = R[w[1]]) >= 0 && (w[0] = R[w[0]]) > 0))))
                && new int[4] instanceof int[] q
                ? IntStream.range(0, qn).mapToObj(j -> (Integer) ((o[n + 3 + 2 * j] + q[3]) % n + 1) instanceof Integer a && (Integer) ((o[n + 4 + 2 * j] + q[3]) % n + 1) instanceof Integer b
                        && (Integer) Math.min(a, b) instanceof Integer l && (Integer) Math.max(a, b) instanceof Integer r
                        && (q[0] = rt[r]) > 0 && (q[1] = 0) == 0
                        && IntStream.range(0, 17).allMatch(s -> ((l >> (16 - s)) & 1) == 1 ? (q[1] += C[L[q[0]]]) >= 0 && (q[0] = R[q[0]]) >= 0 : (q[0] = L[q[0]]) >= 0)
                        && (q[3] = q[1] - (l - 1)) >= 0 ? q[3] : 0).map(String::valueOf).collect(Collectors.joining("\n")) : "");
    }
}
