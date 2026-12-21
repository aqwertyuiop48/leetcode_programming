
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : x == 45 ? (ps[3] = 1) < 0 : ps[2] == 1 && ((o[ps[0]++] = ps[3] == 1 ? -ps[1] : ps[1]) | (ps[1] = 0) | (ps[2] = 0) | (ps[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && new int[80] instanceof int[] cnt && (Integer) 40 instanceof Integer W && new long[5200][40] instanceof long[][] pool && new int[8] instanceof int[] hs
                && IntStream.range(0, n).allMatch(i -> (cnt[o[1 + i]] = 1) > 0)
                && ((IntUnaryOperator) (x -> x * (x - 1) / 2)) instanceof IntUnaryOperator c2
                && ((IntBinaryOperator) ((ids, sh) -> IntStream.range(sh >> 6, W).allMatch(i -> (pool[ids & 8191][i] |= (pool[ids >> 13][i - (sh >> 6)] << (sh & 63)) | ((sh & 63) == 0 || i - (sh >> 6) - 1 < 0 ? 0 : pool[ids >> 13][i - (sh >> 6) - 1] >>> (64 - (sh & 63)))) != 7) ? 1 : 0)) instanceof IntBinaryOperator shiftOr
                && ((IntBinaryOperator) ((id, thr) -> thr <= 0 || IntStream.range(0, Math.min(thr >> 6, W)).allMatch(i -> (pool[id][i] = 0) == 0) && (thr >> 6 >= W || (pool[id][thr >> 6] &= -1L << (thr & 63)) != 7) ? 1 : 0)) instanceof IntBinaryOperator clear
                && ((IntPredicate) (id -> IntStream.range(0, W).allMatch(i -> (pool[id][i] = 0) == 0))) instanceof IntPredicate zero
                && ((IntBinaryOperator) ((id, s) -> s < 0 ? 0 : (int) (pool[id][s >> 6] >>> (s & 63) & 1))) instanceof IntBinaryOperator bit
                && IntStream.rangeClosed(n, 70).anyMatch(m -> IntStream.range(0, n).allMatch(i -> o[1 + i] < m) && IntStream.range(0, (m + 1) * 71).allMatch(id -> zero.test(id)) && (pool[0][0] = 1) == 1
                        && IntStream.range(0, m).allMatch(v -> (Integer) cnt[v] instanceof Integer c
                                && IntStream.rangeClosed(0, m - c).allMatch(k -> c == 0 ? shiftOr.applyAsInt((v * 71 + k) << 13 | ((v + 1) * 71 + k), 0) >= 0
                                        : zero.test(5100) && shiftOr.applyAsInt((v * 71 + k) << 13 | 5100, 0) >= 0 && clear.applyAsInt(5100, c2.applyAsInt(k + 1) - v) >= 0
                                                && shiftOr.applyAsInt(5100 << 13 | ((v + 1) * 71 + k + c), c * v) >= 0 && clear.applyAsInt((v + 1) * 71 + k + c, c2.applyAsInt(k + c)) >= 0)
                                && IntStream.range(0, cnt[v] == 0 ? 0 : m).allMatch(k -> shiftOr.applyAsInt(((v + 1) * 71 + k) << 13 | ((v + 1) * 71 + k + 1), v) >= 0 && clear.applyAsInt((v + 1) * 71 + k + 1, c2.applyAsInt(k + 1)) >= 0))
                        && bit.applyAsInt(m * 71 + m, c2.applyAsInt(m)) == 1 && (hs[0] = m) > 0)
                && (Integer) hs[0] instanceof Integer m && (hs[1] = m) > 0 && (hs[2] = c2.applyAsInt(m)) >= 0 && new int[m + 1] instanceof int[] cc
                && IntStream.range(0, m).map(i -> m - 1 - i).allMatch(v -> (Integer) IntStream.rangeClosed(cnt[v], cnt[v] == 0 ? 0 : hs[1]).filter(c -> hs[2] - c * v >= 0 && bit.applyAsInt(v * 71 + hs[1] - c, hs[2] - c * v) == 1 && (c == 0 || hs[2] - c * v + v >= c2.applyAsInt(hs[1] - c + 1))).findFirst().getAsInt() instanceof Integer c
                        && (cc[v] = c) >= 0 && (hs[1] -= c) >= 0 && (hs[2] -= c * v) >= 0)
                && IntStream.range(0, m).flatMap(v -> IntStream.range(0, cc[v]).map(i -> v)).toArray() instanceof int[] rem
                && new int[m][m] instanceof int[][] adj && new boolean[m] instanceof boolean[] dead
                && IntStream.range(0, m).allMatch(step -> IntStream.range(0, m).filter(i -> !dead[i]).boxed().sorted(Comparator.<Integer>comparingInt(i -> rem[i]).thenComparingInt(i -> i)).mapToInt(Integer::intValue).toArray() instanceof int[] al
                        && (dead[al[0]] = true) && IntStream.range(1, al.length).allMatch(j -> j <= rem[al[0]] ? (adj[al[0]][al[j]] = 1) > 0 : (adj[al[j]][al[0]] = 1) > 0 && --rem[al[j]] > -100))
                ? m + "\n" + Arrays.stream(adj).map(r -> Arrays.stream(r).mapToObj(Integer::toString).collect(Collectors.joining())).collect(Collectors.joining("\n")) : "");
    }
}
