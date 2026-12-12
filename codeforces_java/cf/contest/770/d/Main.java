import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.println(new Scanner(System.in) instanceof Scanner sc && (Integer) sc.nextInt() instanceof Integer n && sc.next() instanceof String s
                && new int[n] instanceof int[] col && new int[n] instanceof int[] dep && new int[]{0, 0, 0} instanceof int[] w
                && IntStream.range(0, n).allMatch(i -> (col[i] = w[0]) >= 0 && (w[0] += 1 + (s.charAt(i) == '[' && s.charAt(i + 1) == ']' ? 3 : 0)) > 0
                        && (s.charAt(i) == '[' ? (dep[i] = ++w[1]) + (w[2] = Math.max(w[2], w[1])) : (dep[i] = w[1]--)) > 0)
                && (Integer) (2 * w[2] + 1) instanceof Integer H && new char[H][w[0]] instanceof char[][] g && Arrays.stream(g).allMatch(r -> new String(r).isEmpty() || IntStream.range(0, r.length).allMatch(j -> (r[j] = ' ') > 0))
                && IntStream.range(0, n).allMatch(i -> (Integer) (s.charAt(i) == '[' ? 1 : -1) instanceof Integer dx && (g[dep[i] - 1][col[i]] = g[H - dep[i]][col[i]] = '+') > 0 && (g[dep[i] - 1][col[i] + dx] = g[H - dep[i]][col[i] + dx] = '-') > 0
                        && IntStream.range(dep[i], H - dep[i]).allMatch(r -> (g[r][col[i]] = '|') > 0))
                ? Arrays.stream(g).map(String::new).collect(Collectors.joining("\n")) : "");
    }
}
