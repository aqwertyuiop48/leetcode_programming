import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(new String(System.in.readAllBytes()).trim().split("\\s+") instanceof String[] w && (Integer) Integer.parseInt(w[0]) instanceof Integer n && (Integer) Integer.parseInt(w[1]) instanceof Integer q
                && new int[n + 1] instanceof int[] head && new int[2 * n + 2] instanceof int[] nx && new int[2 * n + 2] instanceof int[] to && new int[n + 1] instanceof int[] dep && new int[n + 1] instanceof int[] tin
                && new int[n + 1] instanceof int[] stk && new int[]{1, 0} instanceof int[] c && new int[18][n + 1] instanceof int[][] sp
                && IntStream.rangeClosed(1, n).allMatch(i -> (head[i] = -1) < 0 && (tin[i] = -1) < 0)
                && IntStream.rangeClosed(2, n).allMatch(i -> (Integer) Integer.parseInt(w[i]) instanceof Integer p && (to[2 * i] = i) > 0 && (nx[2 * i] = head[p]) > -5 && (head[p] = 2 * i) > 0
                        && (to[2 * i + 1] = p) > 0 && (nx[2 * i + 1] = head[i]) > -5 && (head[i] = 2 * i + 1) > 0)
                && (stk[0] = 1) > 0
                && IntStream.range(0, n).allMatch(z -> (Integer) stk[--c[0]] instanceof Integer u && (tin[u] = c[1]) >= 0 && (sp[0][c[1]++] = dep[u]) >= 0
                        && IntStream.iterate(head[u], e -> e >= 0, e -> nx[e]).allMatch(e -> tin[to[e]] >= 0 || ((dep[to[e]] = dep[u] + 1) > 0 && (stk[c[0]++] = to[e]) > 0)))
                && IntStream.range(1, 18).allMatch(k -> IntStream.rangeClosed(0, n - (1 << k)).allMatch(i -> (sp[k][i] = Math.min(sp[k - 1][i], sp[k - 1][i + (1 << (k - 1))])) >= 0))
                && ((IntBinaryOperator) (u, v) -> u == v ? 0 : ((Integer) (Math.min(tin[u], tin[v]) + 1) instanceof Integer lft && (Integer) Math.max(tin[u], tin[v]) instanceof Integer rgt
                        && (Integer) (31 - Integer.numberOfLeadingZeros(rgt - lft + 1)) instanceof Integer k
                        ? dep[u] + dep[v] - 2 * (Math.min(sp[k][lft], sp[k][rgt - (1 << k) + 1]) - 1) : 0)) instanceof IntBinaryOperator dist
                ? IntStream.range(0, q).mapToObj(z -> (Integer) Integer.parseInt(w[n + 1 + 3 * z]) instanceof Integer a && (Integer) Integer.parseInt(w[n + 2 + 3 * z]) instanceof Integer b && (Integer) Integer.parseInt(w[n + 3 + 3 * z]) instanceof Integer cc
                        && (Integer) dist.applyAsInt(a, b) instanceof Integer ab && (Integer) dist.applyAsInt(a, cc) instanceof Integer ac && (Integer) dist.applyAsInt(b, cc) instanceof Integer bc
                        ? Math.max((ab + ac - bc) / 2, Math.max((ab + bc - ac) / 2, (ac + bc - ab) / 2)) + 1 : 0).map(String::valueOf).collect(Collectors.joining("\n")) : "");
    }
}
