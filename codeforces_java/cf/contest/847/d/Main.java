
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : x == 45 ? (ps[3] = 1) < 0 : ps[2] == 1 && ((o[ps[0]++] = ps[3] == 1 ? -ps[1] : ps[1]) | (ps[1] = 0) | (ps[2] = 0) | (ps[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && (Long) (long) o[1] instanceof Long T && new int[n + 2] instanceof int[] bit && new int[8] instanceof int[] h
                && IntStream.range(0, n).mapToLong(i -> ((long) Math.max(0, o[i + 2] - i - 1) << 20) | (i + 1)).sorted().toArray() instanceof long[] srt
                && Arrays.stream(srt).allMatch(k -> (h[0] = (int) (k & 1048575)) > 0
                        && (IntStream.range(0, 19).anyMatch(z -> !(h[0] <= n && ++bit[h[0]] > 0 && (h[0] += h[0] & -h[0]) > 0)) || true)
                        && (h[1] = (int) Math.min(n, T - 1 - (k >> 20))) > -2000000000 && (h[2] = 0) == 0
                        && (IntStream.range(0, 19).anyMatch(z -> !(h[1] > 0 && (h[2] += bit[h[1]]) >= 0 && (h[1] -= h[1] & -h[1]) >= 0)) || true)
                        && (h[3] = Math.max(h[3], h[2])) >= 0)
                ? h[3] : "");
    }
}
