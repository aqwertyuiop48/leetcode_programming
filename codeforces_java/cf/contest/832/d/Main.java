
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(new String(System.in.readAllBytes()).trim().split("\\s+") instanceof String[] w && (Integer) Integer.parseInt(w[0]) instanceof Integer n && (Integer) Integer.parseInt(w[1]) instanceof Integer q
                && new int[17][n + 1] instanceof int[][] up && new int[n + 1] instanceof int[] dep
                && IntStream.rangeClosed(1, n).allMatch(i -> (up[0][i] = i == 1 ? 1 : Integer.parseInt(w[i])) > 0 && (dep[i] = i == 1 ? 0 : dep[up[0][i]] + 1) >= 0)
                && IntStream.range(1, 17).allMatch(k -> IntStream.rangeClosed(1, n).allMatch(i -> (up[k][i] = up[k - 1][up[k - 1][i]]) > 0))
                && ((IntBinaryOperator) (u, v) -> new int[]{dep[u] >= dep[v] ? u : v, dep[u] >= dep[v] ? v : u} instanceof int[] h && (Integer) Math.abs(dep[u] - dep[v]) instanceof Integer df
                        && IntStream.range(0, 17).allMatch(k -> ((df >> k) & 1) == 0 || (h[0] = up[k][h[0]]) > 0)
                        && IntStream.range(0, 17).allMatch(j -> up[16 - j][h[0]] == up[16 - j][h[1]] || ((h[0] = up[16 - j][h[0]]) > 0 & (h[1] = up[16 - j][h[1]]) > 0))
                        ? dep[u] + dep[v] - 2 * dep[h[0] == h[1] ? h[0] : up[0][h[0]]] : 0) instanceof IntBinaryOperator dist
                ? IntStream.range(0, q).mapToObj(z -> (Integer) Integer.parseInt(w[n + 1 + 3 * z]) instanceof Integer a && (Integer) Integer.parseInt(w[n + 2 + 3 * z]) instanceof Integer b && (Integer) Integer.parseInt(w[n + 3 + 3 * z]) instanceof Integer c
                        && (Integer) dist.applyAsInt(a, b) instanceof Integer ab && (Integer) dist.applyAsInt(a, c) instanceof Integer ac && (Integer) dist.applyAsInt(b, c) instanceof Integer bc
                        ? Math.max((ab + ac - bc) / 2, Math.max((ab + bc - ac) / 2, (ac + bc - ab) / 2)) + 1 : 0).map(String::valueOf).collect(Collectors.joining("\n")) : "");
    }
}
