import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : x == 45 ? (ps[3] = 1) < 0 : ps[2] == 1 && ((o[ps[0]++] = ps[3] == 1 ? -ps[1] : ps[1]) | (ps[1] = 0) | (ps[2] = 0) | (ps[3] = 0)) < 0).count() >= 0

                && (Integer) o[0] instanceof Integer m && (Integer) (m + 2) instanceof Integer N && new int[19 * N] instanceof int[] up && new int[N] instanceof int[] dep
                && new int[N] instanceof int[] s1 && new int[N] instanceof int[] s2 && new int[]{1, 0, 0} instanceof int[] st && (s1[0] = 1) > 0
                && IntStream.range(0, 19).allMatch(k -> (up[k * N + 1] = 1) > 0) && new int[3] instanceof int[] w
                && ((IntBinaryOperator) (a, b) -> (w[0] = dep[a] >= dep[b] ? a : b) > 0 && (w[1] = dep[a] >= dep[b] ? b : a) > 0 && (w[2] = dep[w[0]] - dep[w[1]]) >= 0
                        && IntStream.range(0, 19).allMatch(k -> (w[2] >> k & 1) == 0 || (w[0] = up[k * N + w[0]]) > 0)
                        && (w[0] == w[1] || IntStream.range(0, 19).allMatch(k -> up[(18 - k) * N + w[0]] == up[(18 - k) * N + w[1]]
                                || (w[0] = up[(18 - k) * N + w[0]]) > 0 && (w[1] = up[(18 - k) * N + w[1]]) > 0) && (w[0] = up[w[0]]) > 0)
                        ? dep[a] + dep[b] - 2 * dep[w[0]] : 0) instanceof IntBinaryOperator dist
                ? IntStream.range(0, m).map(i -> (Integer) (i + 2) instanceof Integer v && (dep[v] = dep[o[1 + i]] + 1) > 0 && (up[v] = o[1 + i]) > 0
                        && IntStream.range(1, 19).allMatch(k -> (up[k * N + v] = up[(k - 1) * N + up[(k - 1) * N + v]]) > 0)
                        && (Integer) (st[0] > 0 ? dist.applyAsInt(v, s1[0]) : 0) instanceof Integer d1
                        && (Integer) (st[1] > 0 ? dist.applyAsInt(v, s2[0]) : 0) instanceof Integer d2
                        && (d1 > st[2] ? (st[2] = d1) > 0 && IntStream.range(0, st[1]).allMatch(j -> dist.applyAsInt(v, s2[j]) != st[2] || (s1[st[0]++] = s2[j]) > 0)
                                && (s2[0] = v) > 0 && (st[1] = 1) > 0
                                : d2 > st[2] ? (st[2] = d2) > 0 && IntStream.range(0, st[0]).allMatch(j -> dist.applyAsInt(v, s1[j]) != st[2] || (s2[st[1]++] = s1[j]) > 0)
                                        && (s1[0] = v) > 0 && (st[0] = 1) > 0
                                : d1 == st[2] ? (s2[st[1]++] = v) > 0 : d2 != st[2] || (s1[st[0]++] = v) > 0) ? st[0] + st[1] : 0)
                        .mapToObj(String::valueOf).collect(Collectors.joining("\n")) : "");
    }
}
