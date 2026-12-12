import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 2] instanceof int[] o && new int[4] instanceof int[] st
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((st[1] = st[1] * 10 + x - 48) | (st[2] = 1)) < 0 : x == 45 ? (st[3] = 1) < 0 : st[2] == 1 && ((o[st[0]++] = st[3] == 1 ? -st[1] : st[1]) | (st[1] = 0) | (st[2] = 0) | (st[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && (Integer) o[1] instanceof Integer k1 && (Integer) o[2 + k1] instanceof Integer k2
                && new int[][]{Arrays.copyOfRange(o, 2, 2 + k1), Arrays.copyOfRange(o, 3 + k1, 3 + k1 + k2)} instanceof int[][] mv
                && new int[2 * n] instanceof int[] res && new int[2 * n] instanceof int[] deg && new int[2 * n] instanceof int[] qu && new int[]{0, 0} instanceof int[] qp
                && IntStream.range(0, 2 * n).allMatch(i -> (deg[i] = mv[i / n].length) > 0)
                && (res[0] = 2) > 0 && (res[n] = 2) > 0 && (qu[qp[1]++] = 0) >= 0 && (qu[qp[1]++] = n) > 0
                && IntStream.iterate(0, z -> qp[0] < qp[1], z -> z).allMatch(z -> (Integer) qu[qp[0]++] instanceof Integer s && (Integer) (s / n) instanceof Integer p && (Integer) (s % n) instanceof Integer v
                        && Arrays.stream(mv[1 - p]).map(x -> ((v - x) % n + n) % n).filter(u -> u != 0 && res[(1 - p) * n + u] == 0)
                                .allMatch(u -> res[s] == 2 ? (res[(1 - p) * n + u] = 1) > 0 && (qu[qp[1]++] = (1 - p) * n + u) >= 0
                                        : --deg[(1 - p) * n + u] > 0 || (res[(1 - p) * n + u] = 2) > 0 && (qu[qp[1]++] = (1 - p) * n + u) >= 0))
                ? IntStream.range(0, 2).mapToObj(p -> IntStream.range(1, n).mapToObj(v -> res[p * n + v] == 1 ? "Win" : res[p * n + v] == 2 ? "Lose" : "Loop").collect(Collectors.joining(" "))).collect(Collectors.joining("\n")) : "");
    }
}
