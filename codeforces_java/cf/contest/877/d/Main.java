import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(new String(System.in.readAllBytes()).trim().split("\\s+") instanceof String[] t && (Integer) Integer.parseInt(t[0]) instanceof Integer n && (Integer) Integer.parseInt(t[1]) instanceof Integer m && (Integer) Integer.parseInt(t[2]) instanceof Integer k
                && new byte[n * m] instanceof byte[] g && new int[n * m] instanceof int[] dist && new int[n * m] instanceof int[] q && new int[1] instanceof int[] st && new int[]{-1, 1, 0, 0} instanceof int[] DR && new int[]{0, 0, -1, 1} instanceof int[] DC
                && IntStream.range(0, n).allMatch(i -> IntStream.range(0, m).allMatch(j -> (g[i * m + j] = (byte) t[3 + i].charAt(j)) >= 0 && (dist[i * m + j] = 1 << 30) > 0))
                && (Integer) ((Integer.parseInt(t[3 + n]) - 1) * m + Integer.parseInt(t[4 + n]) - 1) instanceof Integer s && (Integer) ((Integer.parseInt(t[5 + n]) - 1) * m + Integer.parseInt(t[6 + n]) - 1) instanceof Integer e
                && (dist[s] = 0) == 0 && (q[0] = s) >= 0 && (st[0] = 1) > 0
                && (IntStream.range(0, n * m).allMatch(z -> z < st[0] && ((Integer) q[z] instanceof Integer u && (Integer) dist[u] instanceof Integer d && (Integer) (u / m) instanceof Integer r && (Integer) (u % m) instanceof Integer c
                        && IntStream.range(0, 4).allMatch(dir -> ((Integer) DR[dir] instanceof Integer dr && (Integer) DC[dir] instanceof Integer dc && (Integer) (dr * m + dc) instanceof Integer dl
                                && (r + dr >= 0 && r + dr < n && c + dc >= 0 && c + dc < m && g[u + dl] == 46 && dist[u + dl] > d && IntStream.rangeClosed(1, k).allMatch(s2 -> r + dr * s2 >= 0 && r + dr * s2 < n && c + dc * s2 >= 0 && c + dc * s2 < m && g[u + dl * s2] == 46 && dist[u + dl * s2] > d
                                        && (dist[u + dl * s2] == d + 1 || ((dist[u + dl * s2] = d + 1) > 0 && (q[st[0]++] = u + dl * s2) >= 0)))) || true)) || true))
                || true) ? (dist[e] >= 1 << 30 ? -1 : dist[e]) : "");
    }
}
