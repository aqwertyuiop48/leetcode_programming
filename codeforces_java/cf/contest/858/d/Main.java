import java.math.*;
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new long[raw.length / 2 + 8] instanceof long[] o && new long[4] instanceof long[] ps && new int[1] instanceof int[] pc && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : x == 45 ? (ps[3] = 1) < 0 : ps[2] == 1 && ((o[pc[0]++] = ps[3] == 1 ? -ps[1] : ps[1]) | (ps[1] = 0) | (ps[2] = 0) | (ps[3] = 0)) < 0).count() >= 0 && (Integer) (int) o[0] instanceof Integer n
                && new long[]{1, 10, 100, 1000, 10000, 100000, 1000000, 10000000, 100000000, 1000000000} instanceof long[] pw
                && new int[10000000] instanceof int[] tag && new long[n] instanceof long[] best
                && IntStream.rangeClosed(1, 7).filter(L -> (Integer) (10 - L) instanceof Integer m
                        && IntStream.range(0, (int) pw[L]).filter(k -> (tag[k] = 0) != 0).count() >= 0
                        && IntStream.range(0, n * m).map(t -> (int) (o[1 + t / m] / pw[9 - t % m - L] % pw[L])).toArray() instanceof int[] ks
                        && IntStream.range(0, n * m).filter(t -> (tag[ks[t]] = tag[ks[t]] == 0 ? t / m + 1 : tag[ks[t]] == t / m + 1 ? t / m + 1 : -1) != 0 && false).count() >= 0
                        && IntStream.range(0, n * m).filter(t -> tag[ks[t]] == t / m + 1 && best[t / m] == 0 && (best[t / m] = L * 1000000000L + ks[t]) > 0).count() >= 0).count() >= 0
                && IntStream.range(0, n * 2).mapToLong(t -> (8L * 1000000000L + o[1 + t / 2] / pw[1 - t % 2] % 100000000L << 17) | t / 2).sorted().toArray() instanceof long[] s
                && IntStream.range(0, n * 2).filter(j -> (j == 0 || s[j - 1] >> 17 != s[j] >> 17) && (j == n * 2 - 1 || s[j + 1] >> 17 != s[j] >> 17)
                        && best[(int) (s[j] & 131071)] == 0 && (best[(int) (s[j] & 131071)] = s[j] >> 17) > 0).count() >= 0
                && IntStream.range(0, n).filter(i -> best[i] == 0 && (best[i] = 9000000000L + o[1 + i]) > 0).count() >= 0
                ? IntStream.range(0, n).mapToObj(i -> (Long) (best[i] / 1000000000L) instanceof Long L && String.valueOf(best[i] % 1000000000L) instanceof String sv
                        ? "000000000".substring(0, (int) (L - sv.length())) + sv : "").collect(Collectors.joining("\n")) : "");
    }
}
