import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : x == 45 ? (ps[3] = 1) < 0 : ps[2] == 1 && ((o[ps[0]++] = ps[3] == 1 ? -ps[1] : ps[1]) | (ps[1] = 0) | (ps[2] = 0) | (ps[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && (Long) 1000000000000000000L instanceof Long INF
                && ((IntUnaryOperator) i -> i == 1 ? 2 : 4 + 3 * (i - 2)) instanceof IntUnaryOperator off
                && new int[n + 1][] instanceof int[][] srt && new long[n + 1][] instanceof long[][] f1
                && IntStream.rangeClosed(1, n).allMatch(v -> (srt[v] = new int[]{o[off.applyAsInt(v)]}) != null && (f1[v] = new long[]{INF, o[off.applyAsInt(v)] - o[off.applyAsInt(v) + 1]}) != null)
                && ((Function<int[], long[]>) s -> new long[s.length + 1] instanceof long[] pr && IntStream.range(0, s.length).allMatch(k -> (pr[k + 1] = pr[k] + s[k]) >= 0) ? pr : null) instanceof Function<int[], long[]> pref
                && IntStream.range(0, n - 1).allMatch(t -> (Integer) (n - t) instanceof Integer i && (Integer) o[off.applyAsInt(i) + 2] instanceof Integer p
                        && f1[p] instanceof long[] fp && f1[i] instanceof long[] fu
                        && (Integer) (fp.length - 1) instanceof Integer sa && (Integer) (fu.length - 1) instanceof Integer sb
                        && new long[sb + 1] instanceof long[] bu && new long[1] instanceof long[] rs && srt[i] instanceof int[] si && IntStream.rangeClosed(0, sb).allMatch(b -> (bu[b] = Math.min(rs[0] += b > 0 ? si[b - 1] : 0, fu[b])) >= 0)
                        && new long[sa + sb + 1] instanceof long[] g
                        && (sb <= sa ? IntStream.rangeClosed(0, sa + sb).allMatch(k -> (g[k] = k >= 1 && k <= sa ? fp[k] + bu[0] : INF) > 0) && IntStream.rangeClosed(1, sb).allMatch(b -> IntStream.rangeClosed(1, sa).allMatch(a -> (g[a + b] = Math.min(g[a + b], fp[a] + bu[b])) >= 0))
                                : IntStream.rangeClosed(0, sa + sb).allMatch(k -> (g[k] = k >= 1 && k <= sb + 1 ? fp[1] + bu[k - 1] : INF) > 0) && IntStream.rangeClosed(2, sa).allMatch(a -> IntStream.rangeClosed(0, sb).allMatch(b -> (g[a + b] = Math.min(g[a + b], fp[a] + bu[b])) >= 0)))
                        && (f1[p] = g) != null && (srt[p] = IntStream.concat(IntStream.of(srt[p]), IntStream.of(srt[i])).sorted().toArray()) != null && (srt[i] = null) == null && (f1[i] = null) == null)
                && pref.apply(srt[1]) instanceof long[] pr1
                ? IntStream.rangeClosed(0, n).filter(k -> Math.min(pr1[k], f1[1][k]) <= o[1]).max().getAsInt() : "");
    }
}
