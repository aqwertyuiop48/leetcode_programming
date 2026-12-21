
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : x == 45 ? (ps[3] = 1) < 0 : ps[2] == 1 && ((o[ps[0]++] = ps[3] == 1 ? -ps[1] : ps[1]) | (ps[1] = 0) | (ps[2] = 0) | (ps[3] = 0)) < 0).count() >= 0
                && new StringBuilder() instanceof StringBuilder sb && new int[16] instanceof int[] s && new double[8] instanceof double[] g
                && (s[0] = 1) > 0
                && ((BiFunction<double[], double[], int[]>) (X, Y) -> LongStream.range(0, X.length).map(i -> ((long) ((Math.atan2(Y[(int) i], X[(int) i]) + 4) * 1099511627776.0)) << 20 | i).sorted().toArray() instanceof long[] sk
                        && Arrays.stream(sk).mapToInt(k -> (int) (k & 1048575)).toArray() instanceof int[] r && new int[2] instanceof int[] sw
                        && (IntStream.range(0, X.length + 1).anyMatch(z -> (sw[1] = 0) == 0
                                && IntStream.range(0, X.length - 1).allMatch(i -> (sk[i] >> 20) != (sk[i + 1] >> 20) || X[r[i]] * Y[r[i + 1]] - Y[r[i]] * X[r[i + 1]] >= 0
                                        || (sw[0] = r[i]) >= 0 && (r[i] = r[i + 1]) >= 0 && (r[i + 1] = sw[0]) >= 0 && (sw[1] = 1) > 0)
                                && sw[1] == 0) || true) ? r : null) instanceof BiFunction<double[], double[], int[]> srt
                && IntStream.range(0, o[0]).allMatch(tc -> (Integer) o[s[0]] instanceof Integer n && (Integer) (s[0] + 1) instanceof Integer b && (s[0] += 1 + 2 * n) > 0
                        && (Integer) (2 * (n - 1)) instanceof Integer m
                        && new double[m] instanceof double[] vx && new double[m] instanceof double[] vy
                        && IntStream.range(0, m).allMatch(t -> (vx[t] = (t % 2 == 0 ? 1 : -1) * (o[b + 2 * (1 + t / 2)] - o[b])) > -1e18
                                && (vy[t] = (t % 2 == 0 ? 1 : -1) * (o[b + 1 + 2 * (1 + t / 2)] - o[b + 1])) > -1e18)
                        && srt.apply(vx, vy) instanceof int[] od
                        && (IntStream.range(0, m).anyMatch(i -> vx[od[i]] * vy[od[(i + 1) % m]] - vy[od[i]] * vx[od[(i + 1) % m]] == 0
                                && vx[od[i]] * vx[od[(i + 1) % m]] + vy[od[i]] * vy[od[(i + 1) % m]] > 0)
                                ? sb.append("0\n") != null
                                : new double[m + 4] instanceof double[] px && new double[m + 4] instanceof double[] py && new double[m + 4] instanceof double[] dx && new double[m + 4] instanceof double[] dy
                                        && (s[1] = 0) == 0
                                        && IntStream.range(0, m).allMatch(i -> (Integer) (1 + od[i] / 2) instanceof Integer j && (Integer) (1 + od[(i + 1) % m] / 2) instanceof Integer k
                                                && (j.equals(k) || (px[s[1]] = o[b + 2 * j]) > -1e18 && (py[s[1]] = o[b + 1 + 2 * j]) > -1e18
                                                        && (dx[s[1]] = o[b + 2 * k] - o[b + 2 * j]) > -1e18 && (dy[s[1]] = o[b + 1 + 2 * k] - o[b + 1 + 2 * j]) > -1e18
                                                        && (dx[s[1]] * (o[b + 1] - py[s[1]]) - dy[s[1]] * (o[b] - px[s[1]]) > 0
                                                                || (dx[s[1]] = -dx[s[1]]) > -1e18 && (dy[s[1]] = -dy[s[1]]) > -1e18)
                                                        && ++s[1] > 0))
                                        && IntStream.range(0, 4).allMatch(i -> (px[s[1]] = i == 0 || i == 3 ? -1e6 : 1e6) != 0 && (py[s[1]] = i < 2 ? -1e6 : 1e6) != 0
                                                && (dx[s[1]] = i == 0 ? 1 : i == 2 ? -1 : 0) > -2 && (dy[s[1]++] = i == 1 ? 1 : i == 3 ? -1 : 0) > -2)
                                        && (Integer) s[1] instanceof Integer L
                                                                                && srt.apply(Arrays.copyOf(dx, L), Arrays.copyOf(dy, L)) instanceof int[] lo
                                        && new int[L] instanceof int[] u && (s[2] = 0) == 0
                                        && IntStream.range(0, L).allMatch(i -> s[2] > 0 && dx[u[s[2] - 1]] * dy[lo[i]] - dy[u[s[2] - 1]] * dx[lo[i]] == 0 && dx[u[s[2] - 1]] * dx[lo[i]] + dy[u[s[2] - 1]] * dy[lo[i]] > 0
                                                ? (dx[u[s[2] - 1]] * (py[lo[i]] - py[u[s[2] - 1]]) - dy[u[s[2] - 1]] * (px[lo[i]] - px[u[s[2] - 1]]) <= 0 || (u[s[2] - 1] = lo[i]) >= 0)
                                                : (u[s[2]++] = lo[i]) >= 0)
                                        && ((IntPredicate) (zz -> (g[2] = (dx[s[9]] * (py[s[9]] - py[s[8]]) - dy[s[9]] * (px[s[9]] - px[s[8]])) / (dx[s[9]] * dy[s[8]] - dy[s[9]] * dx[s[8]])) > -1e300
                                                && (g[0] = px[s[8]] + g[2] * dx[s[8]]) > -1e300 && (g[1] = py[s[8]] + g[2] * dy[s[8]]) > -1e300)) instanceof IntPredicate it
                                        && ((IntPredicate) (k -> dx[k] * (g[1] - py[k]) - dy[k] * (g[0] - px[k]) > 0)) instanceof IntPredicate lf
                                        && new int[L + 2] instanceof int[] dq && (s[3] = 0) == 0 && (s[4] = 0) == 0
                                        && IntStream.range(0, s[2]).allMatch(i -> (IntStream.range(0, L + 2).anyMatch(z -> !(s[4] - s[3] >= 2
                                                        && (s[8] = dq[s[4] - 2]) >= 0 && (s[9] = dq[s[4] - 1]) >= 0 && it.test(0) && !lf.test(u[i]) && --s[4] >= 0)) || true)
                                                && (IntStream.range(0, L + 2).anyMatch(z -> !(s[4] - s[3] >= 2
                                                        && (s[8] = dq[s[3]]) >= 0 && (s[9] = dq[s[3] + 1]) >= 0 && it.test(0) && !lf.test(u[i]) && ++s[3] >= 0)) || true)
                                                && (dq[s[4]++] = u[i]) >= 0)
                                        && (IntStream.range(0, L + 2).anyMatch(z -> !(s[4] - s[3] >= 3
                                                && (s[8] = dq[s[4] - 2]) >= 0 && (s[9] = dq[s[4] - 1]) >= 0 && it.test(0) && !lf.test(dq[s[3]]) && --s[4] >= 0)) || true)
                                        && (IntStream.range(0, L + 2).anyMatch(z -> !(s[4] - s[3] >= 3
                                                && (s[8] = dq[s[3]]) >= 0 && (s[9] = dq[s[3] + 1]) >= 0 && it.test(0) && !lf.test(dq[s[4] - 1]) && ++s[3] >= 0)) || true)
                                        && (Integer) (s[4] - s[3]) instanceof Integer K
                                        && new double[K] instanceof double[] qx && new double[K] instanceof double[] qy
                                        && IntStream.range(0, K).allMatch(i -> (s[8] = dq[s[3] + i]) >= 0 && (s[9] = dq[s[3] + (i + 1) % K]) >= 0 && it.test(0)
                                                && (qx[i] = g[0]) > -1e300 && (qy[i] = g[1]) > -1e300)
                                        && sb.append(String.format(Locale.ROOT, "%.6f", K < 3 ? 0.0 : Math.abs(IntStream.range(0, K).mapToDouble(i -> (qx[i] - qx[0]) * (qy[(i + 1) % K] - qy[0]) - (qx[(i + 1) % K] - qx[0]) * (qy[i] - qy[0])).sum()) / 2)).append('\n') != null))
                ? sb.toString() : "");
    }
}
