import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : x == 45 ? (ps[3] = 1) < 0 : ps[2] == 1 && ((o[ps[0]++] = ps[3] == 1 ? -ps[1] : ps[1]) | (ps[1] = 0) | (ps[2] = 0) | (ps[3] = 0)) < 0).count() >= 0
                && (Integer) o[4] instanceof Integer n
                && (Double) Math.hypot(o[2] - o[0], o[3] - o[1]) instanceof Double len && (Double) (len * len / 4) instanceof Double h2
                && (Double) (-(o[3] - o[1]) / len) instanceof Double ux && (Double) ((o[2] - o[0]) / len) instanceof Double uy
                && (Double) ((o[0] + o[2]) / 2.0) instanceof Double mx && (Double) ((o[1] + o[3]) / 2.0) instanceof Double my
                && new double[3 * n + 3] instanceof double[] lo && new double[3 * n + 3] instanceof double[] hi && new int[1] instanceof int[] kk && (Double) 1e18 instanceof Double INF
                && IntStream.range(0, n).map(i -> (Double) (1.0 * o[7 + 3 * i]) instanceof Double r
                        && (Double) (ux * (o[5 + 3 * i] - mx) + uy * (o[6 + 3 * i] - my)) instanceof Double p
                        && (Double) ((o[5 + 3 * i] - mx) * (o[5 + 3 * i] - mx) + (o[6 + 3 * i] - my) * (o[6 + 3 * i] - my)) instanceof Double mp2
                        && (Double) (mp2 - h2) instanceof Double d0 && (Double) (d0 - r * r) instanceof Double e && (Double) (p * p - r * r) instanceof Double k2
                        && (Double) (e * e + 4 * h2 * k2) instanceof Double dd && (Double) (e * e - 4 * r * r * h2) instanceof Double c2
                        && new double[2] instanceof double[] rt && new int[1] instanceof int[] nr
                        && (Math.abs(k2) <= 1e-12 * (p * p + r * r)
                                ? (p * e != 0 ? ((rt[0] = c2 / (4 * p * e)) == rt[0]) && (nr[0] = 1) > 0 : true)
                                : dd < 0 ? true
                                : ((Double) (r * Math.sqrt(dd)) instanceof Double sq && (Double) (p * e >= 0 ? p * e + sq : p * e - sq) instanceof Double qq
                                        && (Double) (qq / (2 * k2)) instanceof Double ta && (Double) (qq == 0 ? ta : c2 / (2 * qq)) instanceof Double tb
                                        && (rt[0] = Math.min(ta, tb)) == rt[0] && (rt[1] = Math.max(ta, tb)) == rt[1] && (nr[0] = 2) > 0))
                        && ((DoublePredicate) tt -> Math.abs((d0 - 2 * tt * p) / (Math.sqrt(Math.max(0, mp2 - 2 * tt * p + tt * tt)) + Math.sqrt(h2 + tt * tt))) < r) instanceof DoublePredicate fb
                        ? (int) IntStream.rangeClosed(0, nr[0]).mapToLong(j -> fb.test(nr[0] == 0 ? 0 : j == 0 ? rt[0] - (0.5 * Math.abs(rt[0]) + 1) : j == nr[0] ? rt[j - 1] + 0.5 * Math.abs(rt[j - 1]) + 1 : (rt[j - 1] + rt[j]) / 2)
                                ? (long) ((lo[kk[0]] = j == 0 ? -INF : rt[j - 1]) * 0 + (hi[kk[0]++] = j == nr[0] ? INF : rt[j]) * 0) + 1 : 0L).sum() : 0).sum() >= 0
                && IntStream.range(0, kk[0]).boxed().sorted(Comparator.comparingDouble(i -> lo[i])).mapToInt(Integer::intValue).toArray() instanceof int[] ord
                && new double[3] instanceof double[] sm
                && IntStream.rangeClosed(0, kk[0]).mapToDouble(j -> kk[0] == 0 ? 0
                        : j == 0 ? (sm[0] = lo[ord[0]]) * 0 + (sm[1] = hi[ord[0]]) * 0
                        : j < kk[0] ? (lo[ord[j]] < sm[1] ? (sm[1] = Math.max(sm[1], hi[ord[j]])) * 0 : (sm[0] < 0 && sm[1] > 0 ? (sm[2] = Math.min(-sm[0], sm[1])) * 0 : 0) + (sm[0] = lo[ord[j]]) * 0 + (sm[1] = hi[ord[j]]) * 0)
                        : (sm[0] < 0 && sm[1] > 0 ? (sm[2] = Math.min(-sm[0], sm[1])) * 0 : 0)).sum() == 0
                ? (Object) String.format(Locale.US, "%.10f", Math.sqrt(h2 + sm[2] * sm[2])) : "");
    }
}
