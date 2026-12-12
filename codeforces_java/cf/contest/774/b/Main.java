import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 2] instanceof int[] o && new int[4] instanceof int[] st
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((st[1] = st[1] * 10 + x - 48) | (st[2] = 1)) < 0 : x == 45 ? (st[3] = 1) < 0 : st[2] == 1 && ((o[st[0]++] = st[3] == 1 ? -st[1] : st[1]) | (st[1] = 0) | (st[2] = 0) | (st[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && (Integer) o[1] instanceof Integer m && (Long) (long) o[2] instanceof Long d
                && IntStream.range(0, n).mapToObj(i -> new long[]{o[3 + 2 * i], o[4 + 2 * i]}).sorted((x, y) -> x[0] != y[0] ? Long.compare(y[0], x[0]) : Long.compare(x[1], y[1])).toArray(long[][]::new) instanceof long[][] A
                && IntStream.range(0, m).mapToObj(i -> new long[]{o[3 + 2 * n + 2 * i], o[4 + 2 * n + 2 * i]}).sorted((x, y) -> x[0] != y[0] ? Long.compare(y[0], x[0]) : Long.compare(x[1], y[1])).toArray(long[][]::new) instanceof long[][] Bb
                && new long[n + 1][2] instanceof long[][] pa && IntStream.range(0, n).allMatch(i -> (pa[i + 1][0] = pa[i][0] + A[i][0]) + (pa[i + 1][1] = pa[i][1] + A[i][1]) > 0)
                && new long[m + 1][2] instanceof long[][] pb && IntStream.range(0, m).allMatch(i -> (pb[i + 1][0] = pb[i][0] + Bb[i][0]) + (pb[i + 1][1] = pb[i][1] + Bb[i][1]) > 0)
                && new int[]{m} instanceof int[] j && new long[1] instanceof long[] best
                && IntStream.rangeClosed(1, n).allMatch(i -> IntStream.range(0, m + 1).takeWhile(z -> j[0] >= 1 && pa[i][1] + pb[j[0]][1] > d).allMatch(z -> j[0]-- > 0) && (j[0] < 1 || (best[0] = Math.max(best[0], pa[i][0] + pb[j[0]][0])) >= 0))
                ? best[0] : "");
    }
}
