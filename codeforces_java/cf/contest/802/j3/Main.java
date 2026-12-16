import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(new StringTokenizer(new String(System.in.readAllBytes())) instanceof StringTokenizer tk && (Integer) Integer.parseInt(tk.nextToken()) instanceof Integer n && (Integer) 1 instanceof Integer k
                && new int[n] instanceof int[] head && new int[2 * n] instanceof int[] to && new int[2 * n] instanceof int[] nxt && new int[2 * n] instanceof int[] wt && new int[n] instanceof int[] order && new int[n] instanceof int[] par && new int[n] instanceof int[] w && new int[1] instanceof int[] st
                && new long[n] instanceof long[] A && new long[n] instanceof long[] B && new long[n] instanceof long[] H && new long[n] instanceof long[] Fv
                && IntStream.range(0, n).allMatch(i -> (head[i] = -1) < 0)
                && IntStream.range(0, n - 1).allMatch(i -> (Integer) Integer.parseInt(tk.nextToken()) instanceof Integer u && (Integer) Integer.parseInt(tk.nextToken()) instanceof Integer v && (Integer) Integer.parseInt(tk.nextToken()) instanceof Integer c
                        && (to[2 * i] = v) >= 0 && (to[2 * i + 1] = u) >= 0 && (wt[2 * i] = wt[2 * i + 1] = c) >= 0 && (nxt[2 * i] = head[u]) >= -1 && (head[u] = 2 * i) >= 0 && (nxt[2 * i + 1] = head[v]) >= -1 && (head[v] = 2 * i + 1) >= 0)
                && (par[0] = -1) < 0
                && IntStream.range(0, n).allMatch(i -> IntStream.iterate(head[order[i]], e -> e >= 0, e -> nxt[e]).filter(e -> to[e] != par[order[i]] && (par[to[e]] = order[i]) >= -1 && (w[to[e]] = wt[e]) >= 0 && (order[++st[0]] = to[e]) >= 0).count() >= 0)
                && IntStream.range(0, n).map(i -> order[n - 1 - i]).allMatch(v -> (Long) IntStream.iterate(head[v], e -> e >= 0, e -> nxt[e]).count() instanceof Long d
                        && (Long) (IntStream.iterate(head[v], e -> e >= 0, e -> nxt[e]).map(e -> to[e]).filter(c -> c != par[v]).mapToLong(c -> B[c]).sum() % 1000000007L) instanceof Long sb
                        && (Long) (IntStream.iterate(head[v], e -> e >= 0, e -> nxt[e]).map(e -> to[e]).filter(c -> c != par[v]).mapToLong(c -> w[c] + A[c]).sum() % 1000000007L) instanceof Long sa
                        && new long[]{1, ((d - sb) % 1000000007L + 1000000007L) % 1000000007L} instanceof long[] r && IntStream.range(0, 30).allMatch(b -> (((1000000005L >> b) & 1) == 0 || (r[0] = r[0] * r[1] % 1000000007L) >= 0) && (r[1] = r[1] * r[1] % 1000000007L) >= 0) && (Long) r[0] instanceof Long inv
                        && (v != 0 && d == 1 ? (A[v] = 0) >= 0 && (B[v] = 0) >= 0 : (B[v] = inv) >= 0 && (A[v] = (w[v] + sa) % 1000000007L * inv % 1000000007L) >= 0))
                ? A[0] : "");
    }
}
