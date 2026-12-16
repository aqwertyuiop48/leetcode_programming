import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : x == 45 ? (ps[3] = 1) < 0 : ps[2] == 1 && ((o[ps[0]++] = ps[3] == 1 ? -ps[1] : ps[1]) | (ps[1] = 0) | (ps[2] = 0) | (ps[3] = 0)) < 0).count() >= 0

                && (Integer) o[0] instanceof Integer n && (Integer) o[1] instanceof Integer m && (Integer) o[2] instanceof Integer k && (Integer) o[3] instanceof Integer q && (Integer) (m + 1) instanceof Integer W
                && ((IntPredicate) T -> new int[(n + 1) * W] instanceof int[] a
                        && IntStream.range(0, q).allMatch(i -> o[6 + 3 * i] > T || (a[o[4 + 3 * i] * W + o[5 + 3 * i]] = 1) > 0)
                        && IntStream.range(0, a.length).allMatch(i -> (a[i] += (i >= W ? a[i - W] : 0) + (i % W > 0 ? a[i - 1] : 0) - (i >= W && i % W > 0 ? a[i - W - 1] : 0)) >= 0)
                        && IntStream.range(k * W + k, a.length).anyMatch(i -> i % W >= k && a[i] - a[i - k * W] - a[i - k] + a[i - k * W - k] == k * k)) instanceof IntPredicate chk
                && new int[]{0, 1000000000} instanceof int[] r
                ? chk.test(1000000000) ? (IntStream.range(0, 40).anyMatch(z -> r[0] >= r[1] || ((r[0] + r[1]) / 2 >= 0 && (chk.test((r[0] + r[1]) / 2) ? (r[1] = (r[0] + r[1]) / 2) >= 0 : (r[0] = (r[0] + r[1]) / 2 + 1) >= 0) && false)) || true) ? r[0] : "" : -1 : "");
    }
}
