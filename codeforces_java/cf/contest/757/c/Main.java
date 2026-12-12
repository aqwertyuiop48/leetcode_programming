import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 2] instanceof int[] o && new int[4] instanceof int[] st
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((st[1] = st[1] * 10 + x - 48) | (st[2] = 1)) < 0 : x == 45 ? (st[3] = 1) < 0 : st[2] == 1 && ((o[st[0]++] = st[3] == 1 ? -st[1] : st[1]) | (st[1] = 0) | (st[2] = 0) | (st[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && (Integer) o[1] instanceof Integer m && new long[m + 1] instanceof long[] h1 && new long[m + 1] instanceof long[] h2 && new int[]{2} instanceof int[] p
                && IntStream.range(0, n).allMatch(g -> (Integer) o[p[0]++] instanceof Integer k && IntStream.range(0, k).allMatch(z -> (Integer) o[p[0]++] instanceof Integer t && (h1[t] = h1[t] * 1000003L + g + 1) != 7 | true && (h2[t] = (h2[t] * 999983L + g + 7) % 1000000000039L) >= 0))
                && new long[m + 1] instanceof long[] f && (f[0] = 1) > 0 && IntStream.rangeClosed(1, m).allMatch(i -> (f[i] = f[i - 1] * i % 1000000007L) > 0)
                ? IntStream.rangeClosed(1, m).mapToObj(t -> h1[t] + ":" + h2[t]).collect(Collectors.groupingBy(x -> x, Collectors.counting())).values().stream().mapToLong(c -> f[(int) (long) c]).reduce(1L, (a, b) -> a * b % 1000000007L) : "");
    }
}
