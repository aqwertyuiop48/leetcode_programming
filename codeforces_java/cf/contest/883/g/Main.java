import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : x == 45 ? (ps[3] = 1) < 0 : ps[2] == 1 && ((o[ps[0]++] = ps[3] == 1 ? -ps[1] : ps[1]) | (ps[1] = 0) | (ps[2] = 0) | (ps[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && (Integer) o[1] instanceof Integer m && (Integer) (o[2] - 1) instanceof Integer s
                && new int[n + 2] instanceof int[] deg && new int[2 * m] instanceof int[] adj && new int[m] instanceof int[] orient && new int[2][n] instanceof int[][] vis
                && IntStream.range(0, 2 * m).filter(a -> (a % 2 == 0 || o[3 + 3 * (a >> 1)] == 2) && (deg[(a % 2 == 0 ? o[4 + 3 * (a >> 1)] : o[5 + 3 * (a >> 1)]) + 0]++) < -5).count() == 0
                && IntStream.rangeClosed(1, n).allMatch(i -> (deg[i] += deg[i - 1]) >= 0)
                && new int[n + 2] instanceof int[] fp && IntStream.rangeClosed(0, n).allMatch(i -> (fp[i + 1 - 1 + 0] = i == 0 ? 0 : deg[i - 1]) >= 0)
                && IntStream.range(0, 2 * m).filter(a -> (a % 2 == 0 || o[3 + 3 * (a >> 1)] == 2) && (adj[fp[(a % 2 == 0 ? o[4 + 3 * (a >> 1)] : o[5 + 3 * (a >> 1)])]++] = a) < -5).count() == 0
                && ((IntUnaryOperator) (mode -> new int[n] instanceof int[] q && new int[2] instanceof int[] qs && (vis[mode][s] = 1) > 0 && (q[0] = s) >= 0 && (qs[1] = 1) > 0
                        && (IntStream.range(0, n).allMatch(z -> z < qs[1] && (Integer) q[z] instanceof Integer x
                                && (IntStream.range(deg[x], deg[x + 1]).allMatch(j -> (Integer) adj[j] instanceof Integer a && (Integer) (a >> 1) instanceof Integer e && (o[3 + 3 * e] == 2 ? mode == 1 || (orient[e] != 0 || (orient[e] = a % 2 + 1) > 0) : true)
                                        && (o[3 + 3 * e] == 2 && mode == 1 || (Integer) (a % 2 == 0 ? o[5 + 3 * e] - 1 : o[4 + 3 * e] - 1) instanceof Integer y && (vis[mode][y] != 0 || ((vis[mode][y] = 1) > 0 && (q[qs[1]++] = y) >= 0)))) || true)) || true) ? qs[1] : 0)) instanceof IntUnaryOperator bfs
                && (Integer) bfs.applyAsInt(0) instanceof Integer c0 && (Integer) bfs.applyAsInt(1) instanceof Integer c1
                ? c0 + "\n" + IntStream.range(0, m).filter(e -> o[3 + 3 * e] == 2).mapToObj(e -> orient[e] == 2 ? "-" : "+").collect(Collectors.joining()) + "\n" + c1 + "\n"
                        + IntStream.range(0, m).filter(e -> o[3 + 3 * e] == 2).mapToObj(e -> vis[1][o[4 + 3 * e] - 1] == 1 && vis[1][o[5 + 3 * e] - 1] == 0 ? "-" : "+").collect(Collectors.joining()) : "");
    }
}
