import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : x == 45 ? (ps[3] = 1) < 0 : ps[2] == 1 && ((o[ps[0]++] = ps[3] == 1 ? -ps[1] : ps[1]) | (ps[1] = 0) | (ps[2] = 0) | (ps[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && (Integer) o[1] instanceof Integer m
                && new long[2 * n + 2] instanceof long[] SS
                && IntStream.range(0, 2 * n).allMatch(i -> (SS[i + 1] = SS[i] + (long) m * (Math.abs(o[2 + 2 * ((i + 1) % n)] - o[2 + 2 * (i % n)]) + Math.abs(o[3 + 2 * ((i + 1) % n)] - o[3 + 2 * (i % n)]))) >= 0)
                && (Long) SS[n] instanceof Long T && (Long) (T / m) instanceof Long P
                && new long[2 * n + 4] instanceof long[] pa && new long[2 * n + 4] instanceof long[] pb
                && new double[2 * n + 4] instanceof double[] ex && new double[2 * n + 4] instanceof double[] ey
                && new int[2 * n + 4] instanceof int[] fx && new int[2 * n + 4] instanceof int[] fy
                && new int[8] instanceof int[] s && new long[2] instanceof long[] U
                && (IntStream.range(0, 2 * n + 2).anyMatch(z -> !(SS[s[1] + 1] <= P && ++s[1] > 0)) || true)
                && (IntStream.range(0, 4 * n + 8).anyMatch(z -> !(U[0] < T
                        && (U[1] = Math.min(SS[s[0] + 1], SS[s[1] + 1] - P)) >= 0
                        && (U[1] == U[0] || (pa[s[2]] = U[0]) >= 0 && (pb[s[2]] = U[1]) > 0
                                && (Integer) (s[0] % n) instanceof Integer i && (Integer) (s[1] % n) instanceof Integer j
                                && (Integer) Integer.signum(o[2 + 2 * ((i + 1) % n)] - o[2 + 2 * i]) instanceof Integer dxi
                                && (Integer) Integer.signum(o[3 + 2 * ((i + 1) % n)] - o[3 + 2 * i]) instanceof Integer dyi
                                && (Integer) Integer.signum(o[2 + 2 * ((j + 1) % n)] - o[2 + 2 * j]) instanceof Integer dxj
                                && (Integer) Integer.signum(o[3 + 2 * ((j + 1) % n)] - o[3 + 2 * j]) instanceof Integer dyj
                                && (ex[s[2]] = (o[2 + 2 * j] + dxj * (double) (U[0] + P - SS[s[1]]) / m) - (o[2 + 2 * i] + dxi * (double) (U[0] - SS[s[0]]) / m)) > -1e18
                                && (ey[s[2]] = (o[3 + 2 * j] + dyj * (double) (U[0] + P - SS[s[1]]) / m) - (o[3 + 2 * i] + dyi * (double) (U[0] - SS[s[0]]) / m)) > -1e18
                                && (fx[s[2]] = dxj - dxi) > -3 && (fy[s[2]++] = dyj - dyi) > -3)
                        && (U[1] != SS[s[0] + 1] || ++s[0] > 0)
                        && (U[1] != SS[s[1] + 1] - P || ++s[1] > 0)
                        && (U[0] = U[1]) >= 0)) || true)
                && (Integer) s[2] instanceof Integer K
                && new long[4 * K + 4] instanceof long[] ev && new double[6] instanceof double[] w && new long[2] instanceof long[] bc
                && ((DoublePredicate) (D -> (s[3] = 0) == 0 && (bc[0] = 0) == 0
                        && IntStream.range(0, K).allMatch(k -> (w[0] = fx[k] * fx[k] + fy[k] * fy[k]) > -1
                                && (w[1] = (double) (pb[k] - pa[k]) / m) > 0
                                && (w[0] == 0
                                        ? (ex[k] * ex[k] + ey[k] * ey[k] <= D * D ? (w[2] = 0) == 0 && (w[3] = w[1]) > 0 : (w[2] = 1) > 0 && (w[3] = 0) == 0)
                                        : (w[4] = -(ex[k] * fx[k] + ey[k] * fy[k]) / w[0]) > -1e300
                                                && (w[5] = (ex[k] + fx[k] * w[4]) * (ex[k] + fx[k] * w[4]) + (ey[k] + fy[k] * w[4]) * (ey[k] + fy[k] * w[4])) > -1
                                                && (w[5] > D * D ? (w[2] = 1) > 0 && (w[3] = 0) == 0
                                                        : (w[2] = Math.max(0, w[4] - Math.sqrt((D * D - w[5]) / w[0]))) > -1
                                                                && (w[3] = Math.min(w[1], w[4] + Math.sqrt((D * D - w[5]) / w[0]))) > -1e300))
                                && (w[3] <= w[2]
                                        || (Double) (pa[k] + m * w[2]) instanceof Double c && (Double) (w[3] >= w[1] ? (double) pb[k] : pa[k] + m * w[3]) instanceof Double d
                                                && (Long) (long) Math.floor((d - c) / P) instanceof Long full && (bc[0] += full) >= 0
                                                && (Double) (d - c - full * (double) P) instanceof Double r
                                                && (Double) (c - Math.floor(c / P) * P) instanceof Double c0
                                                && (r <= 0 || (c0 + r <= P
                                                        ? (ev[s[3]++] = Double.doubleToLongBits(c0 + 1.0) | 1L) != 0 && (ev[s[3]++] = Double.doubleToLongBits(c0 + r + 1.0) & ~1L) != 0
                                                        : (ev[s[3]++] = Double.doubleToLongBits(c0 + 1.0) | 1L) != 0 && (ev[s[3]++] = Double.doubleToLongBits(P + 1.0) & ~1L) != 0
                                                                && (ev[s[3]++] = Double.doubleToLongBits(1.0) | 1L) != 0 && (ev[s[3]++] = Double.doubleToLongBits(c0 + r - P + 1.0) & ~1L) != 0))))
                        && Arrays.stream(ev, 0, s[3]).sorted().toArray() instanceof long[] se && new long[2] instanceof long[] cc
                        && (cc[0] = bc[0]) >= 0 && (cc[1] = bc[0]) >= 0
                        && Arrays.stream(se).allMatch(e -> (e & 1) == 1 ? (cc[1] = Math.max(cc[1], ++cc[0])) >= 0 : --cc[0] > Long.MIN_VALUE)
                        && cc[1] >= m)) instanceof DoublePredicate ok
                && new double[]{0, 3000} instanceof double[] bs
                && IntStream.range(0, 34).allMatch(t -> (Double) ((bs[0] + bs[1]) / 2) instanceof Double mid && (ok.test(mid) ? (bs[1] = mid) >= 0 : (bs[0] = mid) >= 0))
                ? String.format(Locale.ROOT, "%.9f%n", bs[1]) : "");
    }
}
