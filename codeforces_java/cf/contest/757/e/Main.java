import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 2] instanceof int[] o && new int[4] instanceof int[] st
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((st[1] = st[1] * 10 + x - 48) | (st[2] = 1)) < 0 : x == 45 ? (st[3] = 1) < 0 : st[2] == 1 && ((o[st[0]++] = st[3] == 1 ? -st[1] : st[1]) | (st[1] = 0) | (st[2] = 0) | (st[3] = 0)) < 0).count() >= 0
                && (Integer) IntStream.range(0, o[0]).map(i -> o[1 + 2 * i]).max().getAsInt() instanceof Integer R
                && new int[(R + 1) * 20] instanceof int[] g && IntStream.of(0).peek(z -> Arrays.setAll(g, i -> i < 20 ? (i == 0 ? 1 : 2) : i % 20 == 0 ? g[i - 20] : (g[i - 1] + g[i - 20]) % 1000000007)).sum() == 0
                && IntStream.rangeClosed(0, 1000000).toArray() instanceof int[] spf
                && IntStream.rangeClosed(2, 1000).filter(i -> spf[i] == i).allMatch(i -> IntStream.iterate(i * i, j -> j <= 1000000, j -> j + i).allMatch(j -> spf[j] != j || (spf[j] = i) > 0))
                && new int[1000001] instanceof int[] ex && new int[1000001] instanceof int[] rest
                && IntStream.rangeClosed(2, 1000000).allMatch(x -> (spf[x / spf[x]] == spf[x] ? (ex[x] = ex[x / spf[x]] + 1) + (rest[x] = rest[x / spf[x]]) : (ex[x] = 1) + (rest[x] = x / spf[x])) > 0)
                && new StringBuilder() instanceof StringBuilder sb
                && IntStream.range(0, o[0]).allMatch(i -> sb.append(IntStream.iterate(o[2 + 2 * i], x -> x > 1, x -> rest[x]).mapToLong(x -> g[o[1 + 2 * i] * 20 + ex[x]]).reduce(1L, (a, b) -> a * b % 1000000007L)).append('\n') != null)
                ? sb : "");
    }
}
