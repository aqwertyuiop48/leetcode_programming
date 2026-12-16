import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : x == 45 ? (ps[3] = 1) < 0 : ps[2] == 1 && ((o[ps[0]++] = ps[3] == 1 ? -ps[1] : ps[1]) | (ps[1] = 0) | (ps[2] = 0) | (ps[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && new int[n * n] instanceof int[] a && new int[]{1} instanceof int[] pp
                && IntStream.range(0, n - 1).allMatch(i -> IntStream.range(i + 1, n).allMatch(j -> (a[i * n + j] = a[j * n + i] = o[pp[0]++]) > 0))
                && (Integer) IntStream.range(0, n * n).filter(x -> x / n != x % n).map(x -> a[x]).min().getAsInt() instanceof Integer m
                && new long[n] instanceof long[] d && new boolean[n] instanceof boolean[] done
                && IntStream.range(0, n).allMatch(i -> (d[i] = 2L * (IntStream.range(0, n).filter(j -> j != i).map(j -> a[i * n + j]).min().getAsInt() - m)) >= 0)
                && IntStream.range(0, n).allMatch(z -> (Integer) IntStream.range(0, n).filter(i -> !done[i]).reduce((x, y) -> d[y] < d[x] ? y : x).getAsInt() instanceof Integer v && (done[v] = true)
                        && IntStream.range(0, n).allMatch(w -> done[w] || (d[w] = Math.min(d[w], d[v] + a[v * n + w] - m)) >= 0))
                ? Arrays.stream(d).mapToObj(x -> "" + (x + (long) (n - 1) * m)).collect(Collectors.joining("\n")) + "\n" : "");
    }
}
