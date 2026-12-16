import java.math.BigInteger;
import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(new StringTokenizer(new String(System.in.readAllBytes())) instanceof StringTokenizer tk && (Integer) Integer.parseInt(tk.nextToken()) instanceof Integer n && (Integer) Integer.parseInt(tk.nextToken()) instanceof Integer k
                && new int[n] instanceof int[] head && new int[2 * n] instanceof int[] to && new int[2 * n] instanceof int[] nxt && new int[2 * n] instanceof int[] wt && new int[n] instanceof int[] order && new int[n] instanceof int[] par && new int[n] instanceof int[] w && new int[1] instanceof int[] st
                && new long[n] instanceof long[] A && new long[n] instanceof long[] B && new long[n] instanceof long[] H && new long[n] instanceof long[] Fv
                && IntStream.range(0, n).allMatch(i -> (head[i] = -1) < 0)
                && IntStream.range(0, n - 1).allMatch(i -> (Integer) Integer.parseInt(tk.nextToken()) instanceof Integer u && (Integer) Integer.parseInt(tk.nextToken()) instanceof Integer v && (Integer) Integer.parseInt(tk.nextToken()) instanceof Integer c
                        && (to[2 * i] = v) >= 0 && (to[2 * i + 1] = u) >= 0 && (wt[2 * i] = wt[2 * i + 1] = c) >= 0 && (nxt[2 * i] = head[u]) >= -1 && (head[u] = 2 * i) >= 0 && (nxt[2 * i + 1] = head[v]) >= -1 && (head[v] = 2 * i + 1) >= 0)
                && (par[0] = -1) < 0
                && IntStream.range(0, n).allMatch(i -> IntStream.iterate(head[order[i]], e -> e >= 0, e -> nxt[e]).filter(e -> to[e] != par[order[i]] && (par[to[e]] = order[i]) >= -1 && (w[to[e]] = wt[e]) >= 0 && (order[++st[0]] = to[e]) >= 0).count() >= 0)
                && IntStream.range(0, n).map(i -> order[n - 1 - i]).allMatch(v -> IntStream.iterate(head[v], e -> e >= 0, e -> nxt[e]).map(e -> to[e]).filter(c -> c != par[v]).boxed().sorted(Comparator.comparingLong(c -> -Fv[c])).mapToInt(Integer::intValue).toArray() instanceof int[] ch
                        && (Long) IntStream.range(0, Math.min(ch.length, k - 1)).mapToLong(r -> Fv[ch[r]]).sum() instanceof Long T1 && (Long) IntStream.range(0, Math.min(ch.length, k)).mapToLong(r -> Fv[ch[r]]).sum() instanceof Long Tk
                        && (Fv[v] = w[v] + T1) >= 0 && (Long) (ch.length == 0 ? 0L : IntStream.range(0, ch.length).mapToLong(r -> H[ch[r]] + (r < k - 1 ? Tk - Fv[ch[r]] : T1)).max().getAsLong()) instanceof Long g && (H[v] = w[v] + g) >= 0 && (A[v] = g) >= 0)
                ? A[0] : "");
    }
}
