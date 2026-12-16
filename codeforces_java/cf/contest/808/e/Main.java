import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0
                        : ps[2] == 1 && ((o[ps[0]++] = ps[1]) | (ps[1] = 0) | (ps[2] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && (Integer) o[1] instanceof Integer m
                && IntStream.rangeClosed(1, 3).mapToObj(w -> IntStream.range(0, n).filter(i -> o[2 + 2 * i] == w).map(i -> -o[3 + 2 * i]).sorted().toArray()).toArray(int[][]::new) instanceof int[][] g
                && new long[m + 1] instanceof long[] val && new int[m + 1] instanceof int[] c1 && new int[m + 1] instanceof int[] c2
                && IntStream.rangeClosed(1, m).allMatch(w -> (Long) val[w - 1] instanceof Long va
                        && (Long) (c1[w - 1] < g[0].length ? va - g[0][c1[w - 1]] : -1L) instanceof Long vb
                        && (Long) (w >= 2 && c2[w - 2] < g[1].length ? val[w - 2] - g[1][c2[w - 2]] : -1L) instanceof Long vc
                        && (Integer) (vb >= vc ? (vb > va ? 1 : 0) : (vc > va ? 2 : 0)) instanceof Integer md
                        && (val[w] = md == 1 ? vb : md == 2 ? vc : va) >= 0
                        && (c1[w] = md == 1 ? c1[w - 1] + 1 : md == 2 ? c1[w - 2] : c1[w - 1]) >= 0
                        && (c2[w] = md == 2 ? c2[w - 2] + 1 : c2[w - 1]) >= 0)
                && new long[g[2].length + 1] instanceof long[] p3 && IntStream.range(0, g[2].length).allMatch(i -> (p3[i + 1] = p3[i] - g[2][i]) >= 0)
                ? IntStream.rangeClosed(0, Math.min(g[2].length, m / 3)).mapToLong(k -> p3[k] + val[m - 3 * k]).max().getAsLong() : "");
    }
}
