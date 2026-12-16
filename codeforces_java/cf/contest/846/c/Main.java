import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : x == 45 ? (ps[3] = 1) < 0 : ps[2] == 1 && ((o[ps[0]++] = ps[3] == 1 ? -ps[1] : ps[1]) | (ps[1] = 0) | (ps[2] = 0) | (ps[3] = 0)) < 0).count() >= 0

                && (Integer) o[0] instanceof Integer n && new long[n + 1] instanceof long[] p
                && IntStream.rangeClosed(1, n).allMatch(i -> (p[i] = p[i - 1] + o[i]) > Long.MIN_VALUE)
                && new int[n + 1] instanceof int[] pm && IntStream.rangeClosed(1, n).allMatch(i -> (pm[i] = p[i] > p[pm[i - 1]] ? i : pm[i - 1]) >= 0)
                && new int[n + 1] instanceof int[] sm && (sm[n] = n) == n && IntStream.range(0, n).map(i -> n - 1 - i).allMatch(i -> (sm[i] = p[i] > p[sm[i + 1]] ? i : sm[i + 1]) >= 0)
                && IntStream.rangeClosed(0, n).boxed().max(Comparator.comparingLong(d -> p[pm[d]] - p[d] + p[sm[d]])).get() instanceof Integer d1
                ? pm[d1] + " " + d1 + " " + sm[d1] : "");
    }
}
