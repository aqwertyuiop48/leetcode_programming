import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : x == 45 ? (ps[3] = 1) < 0 : ps[2] == 1 && ((o[ps[0]++] = ps[3] == 1 ? -ps[1] : ps[1]) | (ps[1] = 0) | (ps[2] = 0) | (ps[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && (Integer) o[1] instanceof Integer k && (Long) 1000000007L instanceof Long M
                && new long[n + 2] instanceof long[] inv && new long[n + 2] instanceof long[] P
                && (inv[1] = 1) + (P[1] = 1) > 0
                && IntStream.rangeClosed(2, n).filter(i -> (inv[i] = (M - (M / i) * inv[(int) (M % i)] % M) % M) < 0).count() == 0
                && IntStream.rangeClosed(1, n - 1).filter(i -> (P[i + 1] = (P[i] + inv[i] * ((P[i] - P[Math.max(0, i - k)] + M) % M)) % M) < 0).count() == 0
                ? (Object) (((LongStream.rangeClosed(1, n).reduce(1, (x, y) -> x * y % M) - LongStream.rangeClosed(1, n - 1).reduce(1, (x, y) -> x * y % M) * P[n] % M) % M + M) % M) : "");
    }
}
