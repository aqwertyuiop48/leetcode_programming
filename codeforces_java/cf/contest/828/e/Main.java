import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(new String(System.in.readAllBytes()).trim().split("\\s+") instanceof String[] w && w[0] instanceof String s && (Integer) s.length() instanceof Integer n && (Integer) Integer.parseInt(w[1]) instanceof Integer q
                && new int[n + 1] instanceof int[] ch && IntStream.rangeClosed(1, n).allMatch(i -> (ch[i] = "ATGC".indexOf(s.charAt(i - 1))) >= 0) && (ch[0] = -1) < 0
                && IntStream.rangeClosed(1, 10).boxed().flatMap(len -> IntStream.range(0, len).boxed().flatMap(res -> IntStream.range(0, 4).mapToObj(c -> new int[(n - res) / len + 2]))).toArray(int[][]::new) instanceof int[][] bit
                && IntStream.rangeClosed(1, 10).allMatch(len -> IntStream.range(0, len).allMatch(res -> IntStream.range(0, 4).allMatch(c -> bit[(len * (len - 1) / 2 + res) * 4 + c] instanceof int[] b
                        && IntStream.range(1, b.length).allMatch(k -> (b[k] += ((k - 1) * len + res <= n && ch[(k - 1) * len + res] == c ? 1 : 0)) >= 0 && (k + (k & -k) >= b.length || (b[k + (k & -k)] += b[k]) >= 0)))))
                && ((IntBinaryOperator) (id, x) -> IntStream.iterate(x, j -> j > 0, j -> j & (j - 1)).map(j -> bit[id][j]).sum()) instanceof IntBinaryOperator pre
                && new int[]{2} instanceof int[] p
                ? IntStream.range(0, q).mapToObj(z -> Integer.parseInt(w[p[0]]) == 1
                        ? (Integer) Integer.parseInt(w[p[0] + 1]) instanceof Integer x && (Integer) "ATGC".indexOf(w[p[0] + 2].charAt(0)) instanceof Integer c && (p[0] += 3) > 0
                        && IntStream.rangeClosed(1, 10).allMatch(len -> bit[(len * (len - 1) / 2 + x % len) * 4 + ch[x]] instanceof int[] bo && bit[(len * (len - 1) / 2 + x % len) * 4 + c] instanceof int[] bn
                                && IntStream.iterate(x / len + 1, j -> j < bo.length, j -> j + (j & -j)).allMatch(j -> (bo[j]-- | 1) != 0 && (bn[j]++ | 1) != 0))
                        && (ch[x] = c) >= 0 ? "" : "?"
                        : (Integer) Integer.parseInt(w[p[0] + 1]) instanceof Integer l && (Integer) Integer.parseInt(w[p[0] + 2]) instanceof Integer r && w[p[0] + 3] instanceof String e && (p[0] += 4) > 0 && (Integer) e.length() instanceof Integer m
                        ? "" + IntStream.range(0, m).map(j -> (Integer) ((m * (m - 1) / 2 + (l + j) % m) * 4 + "ATGC".indexOf(e.charAt(j))) instanceof Integer id && (Integer) ((l + j) % m) instanceof Integer res
                        ? pre.applyAsInt(id, r >= res ? (r - res) / m + 1 : 0) - pre.applyAsInt(id, l - 1 >= res ? (l - 1 - res) / m + 1 : 0) : 0).sum() : "?").filter(t -> !t.isEmpty()).collect(Collectors.joining("\n")) : "");
    }
}
