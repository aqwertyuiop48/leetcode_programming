import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new long[raw.length / 2 + 2] instanceof long[] o && new long[4] instanceof long[] st
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((st[1] = st[1] * 10 + x - 48) + (st[2] = 1)) < 0 : x == 45 ? (st[3] = 1) < 0 : st[2] == 1 && ((o[(int) st[0]++] = st[3] == 1 ? -st[1] : st[1]) + (st[1] = 0) + (st[2] = 0) + (st[3] = 0)) < 0).count() >= 0
                && Integer.valueOf((int) o[0]) instanceof Integer n && Integer.valueOf((int) o[1]) instanceof Integer m
                && LongStream.rangeClosed(1, m).map(e -> (o[(int) (4 + 3 * (e - 1))] << 20) | e).sorted().toArray() instanceof long[] se
                && new int[n + 1] instanceof int[] par && new int[n + 1] instanceof int[] sz && new int[m + 1] instanceof int[] cu && new int[m + 1] instanceof int[] cv && new long[]{0, -1} instanceof long[] g && new int[2] instanceof int[] r2
                && IntStream.rangeClosed(0, n).filter(i -> (par[i] = i) + (sz[i] = 1) < 0).count() == 0
                && new IntUnaryOperator[1] instanceof IntUnaryOperator[] f && (f[0] = x -> par[x] == x ? x : (par[x] = f[0].applyAsInt(par[x]))) != null
                && IntStream.rangeClosed(0, m).filter(i -> (!(i == m || (se[i] >> 20) != g[1]) || (IntStream.range((int) g[0], i).filter(k -> (r2[0] = f[0].applyAsInt(cu[(int) (se[k] & 0xFFFFF)])) >= 0 && (r2[1] = f[0].applyAsInt(cv[(int) (se[k] & 0xFFFFF)])) >= 0
                        && (r2[0] == r2[1] || (sz[r2[0]] < sz[r2[1]] ? (par[r2[0]] = r2[1]) + (sz[r2[1]] += sz[r2[0]]) : (par[r2[1]] = r2[0]) + (sz[r2[0]] += sz[r2[1]])) > 0)).count() + (g[0] = i) + (g[1] = i < m ? se[i] >> 20 : -2) >= 0))
                        && (i == m || ((cu[(int) (se[i] & 0xFFFFF)] = f[0].applyAsInt((int) o[(int) (2 + 3 * ((se[i] & 0xFFFFF) - 1))])) + (cv[(int) (se[i] & 0xFFFFF)] = f[0].applyAsInt((int) o[(int) (3 + 3 * ((se[i] & 0xFFFFF) - 1))]))) >= 0)).count() >= 0
                && Integer.valueOf(2 + 3 * m) instanceof Integer qb && Integer.valueOf((int) o[qb]) instanceof Integer q && new long[(int) st[0] - qb + 1] instanceof long[] keys && new long[]{0, -1, 0} instanceof long[] z
                && IntStream.range(qb + 1, (int) st[0]).filter(t -> z[0] == 0 ? ((z[0] = o[t]) + (z[1] = z[1] + 1)) < 0 : ((z[0] = z[0] - 1) + (keys[(int) z[2]++] = (z[1] << 40) | (o[(int) (4 + 3 * (o[t] - 1))] << 20) | o[t]) < 0)).count() >= 0
                && LongStream.of(Arrays.copyOf(keys, (int) z[2])).sorted().toArray() instanceof long[] sk
                && new boolean[q + 1] instanceof boolean[] bad && new int[n + 1] instanceof int[] qp && new int[n + 1] instanceof int[] qs && new int[n + 1] instanceof int[] qt && new long[]{-1, 0} instanceof long[] pg
                && new IntUnaryOperator[1] instanceof IntUnaryOperator[] qf && (qf[0] = x -> ((qt[x] == pg[1]) || (qt[x] = (int) pg[1]) + (qp[x] = x) + (qs[x] = 1) > 0) && qp[x] == x ? x : (qp[x] = qf[0].applyAsInt(qp[x]))) != null
                && IntStream.range(0, sk.length).filter(i -> (!((sk[i] >> 20) != pg[0]) || (pg[0] = sk[i] >> 20) + (pg[1] = pg[1] + 1) > 0)
                        && (r2[0] = qf[0].applyAsInt(cu[(int) (sk[i] & 0xFFFFF)])) >= 0 && (r2[1] = qf[0].applyAsInt(cv[(int) (sk[i] & 0xFFFFF)])) >= 0
                        && (r2[0] == r2[1] ? (bad[(int) (sk[i] >> 40)] = true) : (qs[r2[0]] < qs[r2[1]] ? (qp[r2[0]] = r2[1]) + (qs[r2[1]] += qs[r2[0]]) : (qp[r2[1]] = r2[0]) + (qs[r2[0]] += qs[r2[1]])) > 0)).count() >= 0
                ? IntStream.range(0, q).mapToObj(i -> bad[i] ? "NO" : "YES").collect(Collectors.joining("\n")) : "");
    }
}
