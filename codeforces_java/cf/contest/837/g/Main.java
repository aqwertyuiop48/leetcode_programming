import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : x == 45 ? (ps[3] = 1) < 0 : ps[2] == 1 && ((o[ps[0]++] = ps[3] == 1 ? -ps[1] : ps[1]) | (ps[1] = 0) | (ps[2] = 0) | (ps[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && (Integer) o[1 + 6 * n] instanceof Integer m
                && (Integer) (n * 57 + 8) instanceof Integer NN
                && new int[NN] instanceof int[] lc && new int[NN] instanceof int[] rc && new long[NN] instanceof long[] sk && new long[NN] instanceof long[] sb
                && new int[n + 1] instanceof int[] root && new int[8] instanceof int[] u && new long[2] instanceof long[] w && new int[2] instanceof int[] tr
                && ((IntUnaryOperator) (rt -> (u[1] = rt) >= 0 && (u[2] = ++u[0]) > 0 && (u[3] = u[2]) > 0 && IntStream.range(0, 19).allMatch(d ->
                        (sk[u[2]] = sk[u[1]] + w[0]) > Long.MIN_VALUE && (sb[u[2]] = sb[u[1]] + w[1]) > Long.MIN_VALUE
                                && (d == 18 || ((u[4] >> (17 - d)) & 1) == 1
                                        ? d == 18 || (lc[u[2]] = lc[u[1]]) >= 0 && (rc[u[2]] = ++u[0]) > 0 && (u[1] = rc[u[1]]) >= 0 && (u[2] = rc[u[2]]) > 0
                                        : (rc[u[2]] = rc[u[1]]) >= 0 && (lc[u[2]] = ++u[0]) > 0 && (u[1] = lc[u[1]]) >= 0 && (u[2] = lc[u[2]]) > 0)) ? u[3] : -1)) instanceof IntUnaryOperator upd
                && IntStream.range(0, n).allMatch(i -> (u[4] = 0) == 0 && (w[0] = 0) == 0 && (w[1] = o[1 + 6 * i + 2]) >= 0 && (tr[0] = upd.applyAsInt(root[i])) >= 0
                        && (u[4] = o[1 + 6 * i] + 1) > 0 && (w[0] = o[1 + 6 * i + 3]) >= 0 && (w[1] = o[1 + 6 * i + 4] - o[1 + 6 * i + 2]) > Long.MIN_VALUE && (tr[1] = upd.applyAsInt(tr[0])) >= 0
                        && (u[4] = o[1 + 6 * i + 1] + 1) > 0 && (w[0] = -o[1 + 6 * i + 3]) > Long.MIN_VALUE && (w[1] = o[1 + 6 * i + 5] - o[1 + 6 * i + 4]) > Long.MIN_VALUE && (root[i + 1] = upd.applyAsInt(tr[1])) >= 0)
                && new StringBuilder() instanceof StringBuilder out && new long[8] instanceof long[] q
                && IntStream.range(0, m).allMatch(i -> (q[0] = 0) == 0 && (q[1] = 0) == 0 && (q[2] = root[o[2 + 6 * n + 3 * i + 1]]) >= 0 && (q[3] = root[o[2 + 6 * n + 3 * i] - 1]) >= 0
                        && (q[4] = (o[2 + 6 * n + 3 * i + 2] + q[5]) % 1000000000L) >= 0 && (q[6] = Math.min(q[4], 200001)) >= 0
                        && IntStream.range(0, 18).allMatch(d -> ((q[6] >> (17 - d)) & 1) == 1
                                ? (q[0] += sk[lc[(int) q[2]]] - sk[lc[(int) q[3]]]) > Long.MIN_VALUE && (q[1] += sb[lc[(int) q[2]]] - sb[lc[(int) q[3]]]) > Long.MIN_VALUE
                                        && (q[2] = rc[(int) q[2]]) >= 0 && (q[3] = rc[(int) q[3]]) >= 0
                                : (q[2] = lc[(int) q[2]]) >= 0 && (q[3] = lc[(int) q[3]]) >= 0)
                        && (q[0] += sk[(int) q[2]] - sk[(int) q[3]]) > Long.MIN_VALUE && (q[1] += sb[(int) q[2]] - sb[(int) q[3]]) > Long.MIN_VALUE
                        && (q[5] = q[0] * q[4] + q[1]) > Long.MIN_VALUE && out.append(q[5]).append('\n') != null)
                ? out : "");
    }
}
