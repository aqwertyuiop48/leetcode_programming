import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0
                        : ps[2] == 1 && ((o[ps[0]++] = ps[1]) | (ps[1] = 0) | (ps[2] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && (Long) 1000000007L instanceof Long M && new long[n + 1] instanceof long[] p && (p[0] = 1) > 0
                && IntStream.rangeClosed(1, n).allMatch(i -> (p[i] = p[i - 1] * 2 % M) > 0) && IntStream.rangeClosed(1, n).map(i -> o[i]).sorted().toArray() instanceof int[] a
                ? IntStream.range(0, n).mapToLong(i -> a[i] % M * ((p[i] - p[n - 1 - i] + M) % M) % M).sum() % M : "");
    }
}
