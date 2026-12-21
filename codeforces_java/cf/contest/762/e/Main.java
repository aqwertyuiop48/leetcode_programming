
import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 2] instanceof int[] o && new int[4] instanceof int[] st
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((st[1] = st[1] * 10 + x - 48) | (st[2] = 1)) < 0 : x == 45 ? (st[3] = 1) < 0 : st[2] == 1 && ((o[st[0]++] = st[3] == 1 ? -st[1] : st[1]) | (st[1] = 0) | (st[2] = 0) | (st[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && (Integer) o[1] instanceof Integer k
                && new int[10002] instanceof int[] fc && IntStream.range(0, n).allMatch(i -> ++fc[o[4 + 3 * i]] > 0) && new int[10003] instanceof int[] off
                && IntStream.rangeClosed(1, 10002).allMatch(f -> (off[f] = off[f - 1] + fc[f - 1]) >= 0)
                && IntStream.range(0, n).boxed().sorted(Comparator.comparingInt(i -> o[2 + 3 * i])).mapToInt(i -> i).toArray() instanceof int[] byX
                && new int[n] instanceof int[] xs && new int[n] instanceof int[] pos && new int[10002] instanceof int[] fill
                && Arrays.stream(byX).allMatch(i -> (Integer) o[4 + 3 * i] instanceof Integer f && (pos[i] = fill[f]) >= 0 && (xs[off[f] + fill[f]++] = o[2 + 3 * i]) > -1)
                && new int[21 * n] instanceof int[] A && new int[21 * n] instanceof int[] B && new int[10002] instanceof int[] p1 && new int[10002] instanceof int[] p2
                && IntStream.range(0, n).boxed().sorted(Comparator.comparingInt(i -> o[2 + 3 * i] - o[3 + 3 * i])).allMatch(j -> (Integer) (o[2 + 3 * j] - o[3 + 3 * j]) instanceof Integer v && (Integer) o[4 + 3 * j] instanceof Integer f
                        && IntStream.rangeClosed(Math.max(1, f - k), Math.min(10000, f + k)).allMatch(g -> (A[21 * j + g - f + k] = (p1[g] = IntStream.range(p1[g], fc[g]).filter(t -> xs[off[g] + t] >= v).findFirst().orElse(fc[g]))) >= 0))
                && IntStream.range(0, n).boxed().sorted(Comparator.comparingInt(i -> o[2 + 3 * i] + o[3 + 3 * i])).allMatch(j -> (Integer) (o[2 + 3 * j] + o[3 + 3 * j]) instanceof Integer v && (Integer) o[4 + 3 * j] instanceof Integer f
                        && IntStream.rangeClosed(Math.max(1, f - k), Math.min(10000, f + k)).allMatch(g -> (B[21 * j + g - f + k] = (p2[g] = IntStream.range(p2[g], fc[g]).filter(t -> xs[off[g] + t] > v).findFirst().orElse(fc[g]))) >= 0))
                && new int[n + 10005] instanceof int[] inb && new int[n / 256 + 10005] instanceof int[] bp && new long[1] instanceof long[] ans
                && IntStream.range(0, n).boxed().sorted(Comparator.comparingInt(i -> -o[3 + 3 * i])).allMatch(j -> (Integer) o[2 + 3 * j] instanceof Integer x && (Integer) o[3 + 3 * j] instanceof Integer r && (Integer) o[4 + 3 * j] instanceof Integer f
                        && (ans[0] += IntStream.rangeClosed(Math.max(1, f - k), Math.min(10000, f + k)).filter(g -> fc[g] > 0).mapToLong(g -> (Integer) A[21 * j + g - f + k] instanceof Integer a && (Integer) B[21 * j + g - f + k] instanceof Integer b
                            ? bp[(off[g] >> 8) + g + (b >> 8)] + inb[off[g] + g + b] - bp[(off[g] >> 8) + g + (a >> 8)] - inb[off[g] + g + a] : 0).sum()) >= 0
                        && IntStream.rangeClosed(pos[j] + 1, Math.min(fc[f], pos[j] | 255)).allMatch(i -> ++inb[off[f] + f + i] > 0)
                        && IntStream.rangeClosed((pos[j] >> 8) + 1, fc[f] >> 8).allMatch(b -> ++bp[(off[f] >> 8) + f + b] > 0))
                ? ans[0] : "");
    }
}
