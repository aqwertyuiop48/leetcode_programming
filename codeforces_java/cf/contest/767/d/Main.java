import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 2] instanceof int[] o && new int[4] instanceof int[] st
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((st[1] = st[1] * 10 + x - 48) | (st[2] = 1)) < 0 : x == 45 ? (st[3] = 1) < 0 : st[2] == 1 && ((o[st[0]++] = st[3] == 1 ? -st[1] : st[1]) | (st[1] = 0) | (st[2] = 0) | (st[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && (Integer) o[1] instanceof Integer m && (Integer) o[2] instanceof Integer k
                && Arrays.copyOfRange(o, 3, 3 + n) instanceof int[] f && IntStream.of(0).peek(z -> Arrays.sort(f)).sum() == 0
                && new int[10000002] instanceof int[] cs && IntStream.range(0, m).allMatch(j -> ++cs[o[3 + n + j] + 1] > 0) && IntStream.rangeClosed(1, 10000001).allMatch(x -> (cs[x] += cs[x - 1]) >= 0)
                && new int[m] instanceof int[] sid && IntStream.range(0, m).allMatch(j -> (sid[cs[o[3 + n + j]]++] = j) >= 0)
                && IntStream.range(0, m).map(j -> o[3 + n + sid[j]]).toArray() instanceof int[] sv
                && (IntPredicate) (x -> new int[]{0, m - x, 0} instanceof int[] p && IntStream.range(0, n + x).allMatch(i -> ((long) (p[0] < n && (p[1] >= m || f[p[0]] <= sv[p[1]]) ? f[p[0]++] : sv[p[1]++]) + 1) * k > i)) instanceof IntPredicate ok
                ? ok.test(0) ? (Integer) IntStream.iterate(1 << 20, b -> b > 0, b -> b >> 1).reduce(0, (x, b) -> x + b <= m && ok.test(x + b) ? x + b : x) instanceof Integer best
                    ? best + "\n" + IntStream.range(m - best, m).mapToObj(i -> String.valueOf(sid[i] + 1)).collect(Collectors.joining(" ")) : "" : "-1" : "");
    }
}
