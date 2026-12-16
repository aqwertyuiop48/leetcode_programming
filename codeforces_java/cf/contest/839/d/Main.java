import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : x == 45 ? (ps[3] = 1) < 0 : ps[2] == 1 && ((o[ps[0]++] = ps[3] == 1 ? -ps[1] : ps[1]) | (ps[1] = 0) | (ps[2] = 0) | (ps[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && (Integer) 1000000 instanceof Integer M && (Long) 1000000007L instanceof Long P
                && new long[M + 1] instanceof long[] f && IntStream.range(0, n).allMatch(i -> ++f[o[1 + i]] > 0)
                && new boolean[M + 1] instanceof boolean[] comp && IntStream.rangeClosed(2, 1000).allMatch(p -> comp[p] || IntStream.iterate(p * p, x -> x <= M, x -> x + p).allMatch(x -> (comp[x] = true)))
                && IntStream.rangeClosed(2, M).filter(p -> !comp[p]).toArray() instanceof int[] pr
                && IntStream.of(pr).allMatch(p -> IntStream.range(0, M / p).allMatch(j -> (f[M / p - j] += f[(M / p - j) * p]) >= 0))
                && new long[n + 1] instanceof long[] p2 && (p2[0] = 1) == 1 && IntStream.rangeClosed(1, n).allMatch(i -> (p2[i] = p2[i - 1] * 2 % P) > 0)
                && IntStream.rangeClosed(1, M).allMatch(g -> (f[g] = f[g] == 0 ? 0 : f[g] * p2[(int) f[g] - 1] % P) >= 0)
                && IntStream.of(pr).allMatch(p -> IntStream.range(0, M / p).allMatch(j -> (f[j + 1] = (f[j + 1] - f[(j + 1) * p] + P) % P) >= 0))
                ? IntStream.rangeClosed(2, M).mapToLong(g -> g * f[g] % P).sum() % P : "");
    }
}
