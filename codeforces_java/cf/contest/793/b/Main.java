import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(new String(System.in.readAllBytes()).trim().split("\\s+") instanceof String[] tk && (Integer) Integer.parseInt(tk[0]) instanceof Integer n && (Integer) Integer.parseInt(tk[1]) instanceof Integer m
                && String.join("", Arrays.copyOfRange(tk, 2, 2 + n)).toCharArray() instanceof char[] g
                && (Integer) IntStream.range(0, n * m).filter(i -> g[i] == 'S').findFirst().getAsInt() instanceof Integer s
                && (Integer) IntStream.range(0, n * m).filter(i -> g[i] == 'T').findFirst().getAsInt() instanceof Integer e
                && new int[]{-1, 1, -m, m} instanceof int[] dd && new int[n * m * 4] instanceof int[] dist && new int[n * m * 8] instanceof int[] dq && new int[]{n * m * 4, n * m * 4} instanceof int[] hp
                && IntStream.of(0).peek(z -> Arrays.fill(dist, 99)).sum() == 0
                && IntStream.range(0, 4).allMatch(d -> (dist[s * 4 + d] = 0) == 0 && (dq[hp[1]++] = s * 4 + d) >= 0)
                && IntStream.iterate(0, z -> hp[0] < hp[1], z -> z).allMatch(z -> (Integer) dq[hp[0]++] instanceof Integer st && (Integer) (st / 4) instanceof Integer u && (Integer) (st % 4) instanceof Integer d
                        && (dist[st] > 2 || IntStream.range(0, 4).allMatch(nd -> (Integer) (u + dd[nd]) instanceof Integer v
                                && (v < 0 || v >= n * m || (nd < 2 && v / m != u / m) || g[v] == '*'
                                        || ((Integer) (dist[st] + (nd == d ? 0 : 1)) instanceof Integer w && (w >= dist[v * 4 + nd]
                                                || (dist[v * 4 + nd] = w) >= 0 && (nd == d ? (dq[--hp[0]] = v * 4 + nd) >= 0 : (dq[hp[1]++] = v * 4 + nd) >= 0)))))))
                ? (IntStream.range(0, 4).anyMatch(d -> dist[e * 4 + d] <= 2) ? "YES" : "NO") : "");
    }
}
