
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : x == 45 ? (ps[3] = 1) < 0 : ps[2] == 1 && ((o[ps[0]++] = ps[3] == 1 ? -ps[1] : ps[1]) | (ps[1] = 0) | (ps[2] = 0) | (ps[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && (Integer) o[1] instanceof Integer q
                && new double[2 * n + 2] instanceof double[] vx && new double[2 * n + 2] instanceof double[] vy
                && (Double) IntStream.range(0, n).mapToDouble(i -> (double) o[2 + 2 * i] * o[3 + 2 * ((i + 1) % n)] - (double) o[2 + 2 * ((i + 1) % n)] * o[3 + 2 * i]).sum() instanceof Double sg
                && IntStream.range(0, n).allMatch(i -> (Integer) (sg > 0 ? i : n - 1 - i) instanceof Integer s
                        && (vx[i] = o[2 + 2 * s]) > -1e18 && (vy[i] = o[3 + 2 * s]) > -1e18)
                && IntStream.rangeClosed(0, n).allMatch(i -> (vx[n + i] = vx[i]) > -1e18 && (vy[n + i] = vy[i]) > -1e18)
                && new double[2 * n + 2] instanceof double[] pc
                && IntStream.range(0, 2 * n + 1).allMatch(i -> (pc[i + 1] = pc[i] + (vx[i] * vy[i + 1] - vx[i + 1] * vy[i])) > -1e300)
                && (Double) (pc[n] / 2) instanceof Double HA
                && new double[2] instanceof double[] P && new double[2] instanceof double[] R
                && new double[12] instanceof double[] g && new double[4] instanceof double[] bs && new int[20] instanceof int[] ib
                && new IntPredicate[1] instanceof IntPredicate[] rs
                && (rs[0] = t -> ib[2] >= ib[3]
                                || ((ib[5] = (ib[2] + ib[3] + 1) >> 1) > 0
                                && (ib[6] = R[0] * (vy[ib[5]] - P[1]) - R[1] * (vx[ib[5]] - P[0]) > 0
                                        || (R[0] * (vy[ib[5]] - P[1]) - R[1] * (vx[ib[5]] - P[0]) == 0 && R[0] * (vx[ib[5]] - P[0]) + R[1] * (vy[ib[5]] - P[1]) > 0) ? 0 : 1) >= 0
                                && (ib[5] == ib[9] || (ib[6] != ib[11] ? ib[6] < ib[11]
                                        : (ib[16] == 0 ? 1 : -1) * ((vx[ib[5]] - P[0]) * g[2] - (vy[ib[5]] - P[1]) * g[1]) >= 0)
                                        ? (ib[2] = ib[5]) >= 0 : (ib[3] = ib[5] - 1) >= -1) && rs[0].test(0))) != null
                && ((IntPredicate) (zz -> (ib[2] = ib[0]) >= 0 && (ib[3] = ib[1]) >= 0
                        && (g[10] = (ib[16] == 0 ? 1 : -1) * (R[0] * g[2] - R[1] * g[1])) > -1e300
                        && (g[11] = (ib[16] == 0 ? 1 : -1) * (R[0] * g[1] + R[1] * g[2])) > -1e300
                        && (ib[11] = g[10] > 0 || (g[10] == 0 && g[11] > 0) ? 0 : 1) >= 0
                        && rs[0].test(0))) instanceof IntPredicate sec
                && ((IntPredicate) (zz -> (ib[17] != 0 || (g[1] = Math.cos(g[0])) > -2 && (g[2] = Math.sin(g[0])) > -2)
                        && (ib[17] == 1 ? (ib[7] = ib[18]) >= 0 : (ib[0] = ib[12]) >= 0 && (ib[1] = ib[13]) >= 0 && (ib[16] = 0) == 0 && sec.test(0) && (ib[7] = ib[2]) >= 0)
                        && (ib[17] == 2 ? (ib[8] = ib[18]) >= 0 : (ib[0] = ib[14]) >= 0 && (ib[1] = ib[15]) >= 0 && (ib[16] = 1) > 0 && sec.test(0) && (ib[8] = ib[2]) >= 0)
                        && (g[4] = ((vx[ib[7]] - P[0]) * (vy[ib[7] + 1] - vy[ib[7]]) - (vy[ib[7]] - P[1]) * (vx[ib[7] + 1] - vx[ib[7]])) / (g[1] * (vy[ib[7] + 1] - vy[ib[7]]) - g[2] * (vx[ib[7] + 1] - vx[ib[7]]))) > -1e300
                        && (g[5] = ((vx[ib[8]] - P[0]) * (vy[ib[8] + 1] - vy[ib[8]]) - (vy[ib[8]] - P[1]) * (vx[ib[8] + 1] - vx[ib[8]])) / (-g[1] * (vy[ib[8] + 1] - vy[ib[8]]) + g[2] * (vx[ib[8] + 1] - vx[ib[8]]))) > -1e300
                        && (g[6] = P[0] + g[4] * g[1]) > -1e300 && (g[7] = P[1] + g[4] * g[2]) > -1e300
                        && (g[8] = P[0] - g[5] * g[1]) > -1e300 && (g[9] = P[1] - g[5] * g[2]) > -1e300
                        && (g[3] = (g[6] * vy[ib[7] + 1] - vx[ib[7] + 1] * g[7]) + (pc[ib[8]] - pc[ib[7] + 1]) + (vx[ib[8]] * g[9] - g[8] * vy[ib[8]]) + (g[8] * g[7] - g[6] * g[9])) > -1e300)) instanceof IntPredicate ev
                && new StringBuilder() instanceof StringBuilder sb
                && IntStream.range(0, q).allMatch(j ->
                        (P[0] = o[2 + 2 * n + 2 * j]) > -1e18 && (P[1] = o[3 + 2 * n + 2 * j]) > -1e18
                                && (ib[10] = (vx[1] - vx[0]) * (P[1] - vy[0]) - (vy[1] - vy[0]) * (P[0] - vx[0]) > 0
                                        && (vx[n - 1] - vx[0]) * (P[1] - vy[0]) - (vy[n - 1] - vy[0]) * (P[0] - vx[0]) < 0 ? 1 : 0) >= 0
                                && (ib[10] == 0 || (ib[2] = 1) > 0 && (ib[3] = n - 1) >= 0
                                        && IntStream.range(0, 17).allMatch(t -> ib[2] >= ib[3]
                                                || (ib[5] = (ib[2] + ib[3] + 1) >> 1) > 0
                                                && ((vx[ib[5]] - vx[0]) * (P[1] - vy[0]) - (vy[ib[5]] - vy[0]) * (P[0] - vx[0]) > 0 ? (ib[2] = ib[5]) > 0 : (ib[3] = ib[5] - 1) >= 0))
                                        && (ib[10] = (vx[ib[2] + 1] - vx[ib[2]]) * (P[1] - vy[ib[2]]) - (vy[ib[2] + 1] - vy[ib[2]]) * (P[0] - vx[ib[2]]) > 0 ? 1 : 0) >= 0)
                                && (ib[10] == 0
                                        ? sb.append("-1\n") != null
                                        : (R[0] = vx[0] - P[0]) > -1e18 && (R[1] = vy[0] - P[1]) > -1e18
                                        && (g[1] = 1) > 0 && (g[2] = 0) == 0 && (ib[16] = 0) == 0 && (ib[9] = 0) == 0
                                        && (ib[0] = 0) == 0 && (ib[1] = n - 1) >= 0 && sec.test(0) && (ib[9] = ib[2]) >= 0
                                        && (ib[9] = vy[ib[9]] - P[1] == 0 && vx[ib[9]] - P[0] > 0 ? (ib[9] == 0 ? n - 1 : ib[9] - 1) : ib[9]) >= 0
                                        && (R[0] = 1) > 0 && (R[1] = 0) == 0
                                        && (ib[12] = ib[9]) >= 0 && (ib[13] = ib[9] + n - 1) >= 0 && (ib[14] = ib[9]) >= 0 && (ib[15] = ib[9] + n) >= 0
                                        && (ib[17] = 0) == 0 && (bs[0] = 0) == 0 && (bs[1] = Math.PI) > 0 && (g[0] = 0) == 0 && ev.test(0) && (bs[2] = g[3] - HA) > -1e300
                                        && (ib[12] = ib[7]) >= 0 && (ib[14] = ib[8]) >= 0
                                        && (g[0] = Math.PI) > 0 && ev.test(0) && (ib[13] = ib[7]) >= 0 && (ib[15] = ib[8]) >= 0
                                        && (ib[17] = 0) == 0 && (IntStream.range(0, 150).anyMatch(t -> bs[1] - bs[0] < 1e-15
                                                || ((ib[17] = ib[13] > ib[12] ? 1 : ib[15] > ib[14] ? 2 : 0) >= 0
                                                && (ib[17] == 1 ? (ib[18] = ((ib[12] + ib[13] + 1) >> 1) - 1) >= 0 && (g[1] = vx[ib[18] + 1] - P[0]) > -1e300 && (g[2] = vy[ib[18] + 1] - P[1]) > -1e300 && (g[0] = Math.atan2(g[2], g[1])) > -1e300
                                                        : ib[17] == 2 ? (ib[18] = ((ib[14] + ib[15] + 1) >> 1) - 1) >= 0 && (g[1] = P[0] - vx[ib[18] + 1]) > -1e300 && (g[2] = P[1] - vy[ib[18] + 1]) > -1e300 && (g[0] = Math.atan2(g[2], g[1])) > -1e300
                                                        : (g[0] = (bs[0] + bs[1]) / 2) >= 0)
                                                && ev.test(0)
                                                && ((g[3] - HA) * bs[2] > 0
                                                        ? (bs[0] = g[0]) >= 0 && (ib[12] = ib[17] == 1 ? ib[7] + 1 : ib[7]) >= 0 && (ib[14] = ib[17] == 2 ? ib[8] + 1 : ib[8]) >= 0
                                                        : (bs[1] = g[0]) >= 0 && (ib[13] = ib[7]) >= 0 && (ib[15] = ib[8]) >= 0)
                                                && false)) | true)
                                        && (Long) Math.round(((bs[0] + bs[1]) / 2 >= Math.PI - 1e-9 ? 0 : (bs[0] + bs[1]) / 2) * 1e15) instanceof Long rv
                                        && sb.append(rv / 1000000000000000L).append('.').append(Long.toString(rv % 1000000000000000L + 1000000000000000L).substring(1)).append('\n') != null))
                ? sb.toString() : "");
    }
}
