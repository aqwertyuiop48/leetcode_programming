import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : x == 45 ? (ps[3] = 1) < 0 : ps[2] == 1 && ((o[ps[0]++] = ps[3] == 1 ? -ps[1] : ps[1]) | (ps[1] = 0) | (ps[2] = 0) | (ps[3] = 0)) < 0).count() >= 0

                && (Integer) o[0] instanceof Integer n && (Integer) o[1] instanceof Integer m && (Integer) o[2] instanceof Integer k
                && ((IntPredicate) T -> IntStream.concat(IntStream.concat(IntStream.of(1, n + 1), IntStream.range(0, k).map(i -> Math.max(1, o[3 + 2 * i] - T))), IntStream.range(0, k).map(i -> Math.min(n, o[3 + 2 * i] + T) + 1)).sorted().distinct().toArray() instanceof int[] xs
                        && IntStream.concat(IntStream.concat(IntStream.of(1, m + 1), IntStream.range(0, k).map(i -> Math.max(1, o[4 + 2 * i] - T))), IntStream.range(0, k).map(i -> Math.min(m, o[4 + 2 * i] + T) + 1)).sorted().distinct().toArray() instanceof int[] ys
                        && (Integer) (ys.length) instanceof Integer W && new int[xs.length * W] instanceof int[] a
                        && IntStream.range(0, k).allMatch(i -> (Integer) Arrays.binarySearch(xs, Math.max(1, o[3 + 2 * i] - T)) instanceof Integer x1 && (Integer) Arrays.binarySearch(xs, Math.min(n, o[3 + 2 * i] + T) + 1) instanceof Integer x2
                                && (Integer) Arrays.binarySearch(ys, Math.max(1, o[4 + 2 * i] - T)) instanceof Integer y1 && (Integer) Arrays.binarySearch(ys, Math.min(m, o[4 + 2 * i] + T) + 1) instanceof Integer y2
                                && ++a[x1 * W + y1] > -9 && --a[x2 * W + y1] < 9 && --a[x1 * W + y2] < 9 && ++a[x2 * W + y2] > -9)
                        && IntStream.range(0, a.length).allMatch(i -> (a[i] += (i >= W ? a[i - W] : 0) + (i % W > 0 ? a[i - 1] : 0) - (i >= W && i % W > 0 ? a[i - W - 1] : 0)) > -99)
                        && IntStream.range(0, a.length).filter(i -> i / W < xs.length - 1 && i % W < W - 1 && a[i] == 0).toArray() instanceof int[] un
                        && (un.length == 0 || Arrays.stream(un).map(i -> xs[i / W + 1] - 1).max().getAsInt() - Arrays.stream(un).map(i -> xs[i / W]).min().getAsInt() <= 2 * T
                                && Arrays.stream(un).map(i -> ys[i % W + 1] - 1).max().getAsInt() - Arrays.stream(un).map(i -> ys[i % W]).min().getAsInt() <= 2 * T)) instanceof IntPredicate chk
                && new int[]{0, Math.max(n, m)} instanceof int[] r
                && (IntStream.range(0, 40).anyMatch(z -> r[0] >= r[1] || ((r[0] + r[1]) / 2 > -1 && (chk.test((r[0] + r[1]) / 2) ? (r[1] = (r[0] + r[1]) / 2) >= 0 : (r[0] = (r[0] + r[1]) / 2 + 1) >= 0) && false)) || true)
                ? r[0] : "");
    }
}
