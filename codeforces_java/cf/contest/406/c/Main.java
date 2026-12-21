
import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 4] instanceof int[] o && new int[4] instanceof int[] ps
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : x == 45 ? (ps[3] = 1) < 0 : ps[2] == 1 && ((o[ps[0]++] = ps[3] == 1 ? -ps[1] : ps[1]) | (ps[1] = 0) | (ps[2] = 0) | (ps[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && (Integer) o[1] instanceof Integer m
                && m % 2 == 0
                && new int[n + 1] instanceof int[] head && IntStream.of(0).peek(z -> Arrays.fill(head, -1)).sum() == 0
                && new int[2 * m] instanceof int[] nxt && new int[2 * m] instanceof int[] to
                && IntStream.range(0, m).allMatch(i -> (Integer) o[2 + 2 * i] instanceof Integer x && (Integer) o[3 + 2 * i] instanceof Integer y
                        && (to[2 * i] = y) > 0 && (nxt[2 * i] = head[x]) >= -1 && (head[x] = 2 * i) >= 0
                        && (to[2 * i + 1] = x) > 0 && (nxt[2 * i + 1] = head[y]) >= -1 && (head[y] = 2 * i + 1) >= 0)
                && new boolean[m + 1] instanceof boolean[] used && new boolean[n + 1] instanceof boolean[] vis
                && new int[n + 2] instanceof int[] sv && new int[n + 2] instanceof int[] sp && new int[n + 2] instanceof int[] si && new int[n + 2] instanceof int[] sb
                && new int[m + 2] instanceof int[] pst && new int[]{0, 0, 1} instanceof int[] pt
                && new StringBuilder() instanceof StringBuilder out
                && IntStream.rangeClosed(1, n).allMatch(root -> vis[root] || ((vis[root] = true)
                        && (pt[1] = 0) == 0 && (sv[0] = root) > 0 && (sp[0] = -1) < 0 && (si[0] = head[root]) >= -1 && (sb[0] = pt[0]) >= 0
                        && IntStream.iterate(0, z -> pt[1] >= 0, z -> z).allMatch(z ->
                                (Integer) pt[1] instanceof Integer dp && (Integer) sv[dp] instanceof Integer v && (Integer) si[dp] instanceof Integer e
                                        && (e >= 0
                                                ? (si[dp] = nxt[e]) >= -1 && (used[e >> 1] || ((used[e >> 1] = true) && (Integer) to[e] instanceof Integer u
                                                        && (vis[u] ? (pst[pt[0]++] = u) > 0
                                                                : (vis[u] = true) && (sv[dp + 1] = u) > 0 && (sp[dp + 1] = v) > 0 && (si[dp + 1] = head[u]) >= -1 && (sb[dp + 1] = pt[0]) >= 0 && ++pt[1] > 0)))
                                                : (Integer) (pt[0] - sb[dp]) instanceof Integer cnt
                                                        && IntStream.range(0, cnt / 2).allMatch(i -> out.append(pst[sb[dp] + 2 * i]).append(' ').append(v).append(' ').append(pst[sb[dp] + 2 * i + 1]).append('\n') != null)
                                                        && (cnt % 2 == 0 || sp[dp] < 0 || out.append(pst[pt[0] - 1]).append(' ').append(v).append(' ').append(sp[dp]).append('\n') != null)
                                                        && (cnt % 2 == 0 || sp[dp] >= 0 || (pt[2] = 0) == 0)
                                                        && (pt[0] = sb[dp]) >= 0
                                                        && (--pt[1] < 0 || cnt % 2 == 1 && sp[dp] >= 0 || (pst[pt[0]++] = v) > 0)))))
                ? (pt[2] == 1 ? out.toString() : "No solution\n") : "No solution\n");
    }
}
