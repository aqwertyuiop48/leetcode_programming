
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.println(new java.io.BufferedReader(new java.io.InputStreamReader(System.in)).lines().flatMap(l -> Arrays.stream(l.trim().split("\s+"))).filter(w -> !w.isEmpty()).toArray(String[]::new) instanceof String[] w
            && Integer.valueOf(w[0]) instanceof Integer r && Integer.valueOf(w[1]) instanceof Integer c
            && String.join("", Arrays.copyOfRange(w, 2, 2 + r)) instanceof String G
            && G.toCharArray() instanceof char[] g
            && IntStream.generate(() -> -1).limit(r * c).toArray() instanceof int[] d
            && new int[r * c] instanceof int[] q && new int[]{1} instanceof int[] qn
            && (q[0] = G.indexOf('E')) >= 0 && (d[q[0]] = 0) == 0
            && ((IntBinaryOperator) (p, np) -> g[np] == 'T' || d[np] >= 0 ? 0 : ((d[np] = d[p] + 1) + (q[qn[0]++] = np)) * 0) instanceof IntBinaryOperator tv
            && IntStream.iterate(0, h -> h < qn[0], h -> h + 1).allMatch(h ->
                (q[h] >= c ? tv.applyAsInt(q[h], q[h] - c) : 0)
                + (q[h] + c < r * c ? tv.applyAsInt(q[h], q[h] + c) : 0)
                + (q[h] % c > 0 ? tv.applyAsInt(q[h], q[h] - 1) : 0)
                + (q[h] % c < c - 1 ? tv.applyAsInt(q[h], q[h] + 1) : 0) == 0)
            && Integer.valueOf(d[G.indexOf('S')]) instanceof Integer ds
            ? IntStream.range(0, r * c).filter(p -> d[p] >= 0 && d[p] <= ds && g[p] >= '0' && g[p] <= '9').map(p -> g[p] - '0').sum() : "");
    }
}
