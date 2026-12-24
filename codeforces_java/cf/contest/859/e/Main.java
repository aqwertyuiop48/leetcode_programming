import java.math.*;
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : x == 45 ? (ps[3] = 1) < 0 : ps[2] == 1 && ((o[ps[0]++] = ps[3] == 1 ? -ps[1] : ps[1]) | (ps[1] = 0) | (ps[2] = 0) | (ps[3] = 0)) < 0).count() >= 0 && (Integer) o[0] instanceof Integer n && new int[2 * n + 3] instanceof int[] p && new int[2 * n + 3] instanceof int[] sz
                && new int[2 * n + 3] instanceof int[] ec && new int[2 * n + 3] instanceof int[] sl
                && IntStream.range(0, 2 * n + 3).filter(i -> (p[i] = i) + (sz[i] = 1) > 0).count() >= 0
                && new IntUnaryOperator[1] instanceof IntUnaryOperator[] fd
                && ((fd[0] = x -> new int[]{x} instanceof int[] c && IntStream.range(0, 64).anyMatch(z -> p[c[0]] == c[0] || ((p[c[0]] = p[p[c[0]]]) + (c[0] = p[c[0]])) < 0) ? c[0] : -1) != null)
                && IntStream.range(0, n).filter(i -> (Integer) fd[0].applyAsInt(o[1 + 2 * i]) instanceof Integer a && (Integer) fd[0].applyAsInt(o[2 + 2 * i]) instanceof Integer b
                        && a - b != 0 && (sz[a] < sz[b] ? (p[a] = b) + (sz[b] += sz[a]) : (p[b] = a) + (sz[a] += sz[b])) > 0).count() >= 0
                && IntStream.range(0, n).filter(i -> (Integer) fd[0].applyAsInt(o[1 + 2 * i]) instanceof Integer r && ec[r]++ >= 0
                        && (o[1 + 2 * i] == o[2 + 2 * i] ? (sl[r] = 1) > 0 : true)).count() >= 0
                ? (Object) IntStream.rangeClosed(1, 2 * n).filter(r -> p[r] == r && ec[r] > 0).mapToLong(r -> ec[r] == sz[r] - 1 ? sz[r] : sl[r] == 1 ? 1 : 2)
                        .reduce(1L, (u, w) -> u * w % 1000000007L) : "");
    }
}
