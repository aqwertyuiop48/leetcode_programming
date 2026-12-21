
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : x == 45 ? (ps[3] = 1) < 0 : ps[2] == 1 && ((o[ps[0]++] = ps[3] == 1 ? -ps[1] : ps[1]) | (ps[1] = 0) | (ps[2] = 0) | (ps[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && (Long) (long) o[1] instanceof Long x && (Long) (long) o[2] instanceof Long y && (Integer) 2000010 instanceof Integer SZ
                && new int[SZ] instanceof int[] cnt && new long[SZ] instanceof long[] sm && new boolean[1000010] instanceof boolean[] comp
                && IntStream.range(0, n).allMatch(i -> ++cnt[o[3 + i]] > 0 && (sm[o[3 + i]] += o[3 + i]) > 0)
                && IntStream.range(1, SZ).allMatch(i -> (cnt[i] += cnt[i - 1]) >= 0 && (sm[i] += sm[i - 1]) >= 0)
                && (Integer) IntStream.range(0, n).map(i -> o[3 + i]).max().getAsInt() instanceof Integer mx
                && IntStream.rangeClosed(2, 1000).filter(i -> !comp[i]).allMatch(i -> IntStream.rangeClosed(i, 1000009 / i).allMatch(j -> comp[i * j] = true))
                ? IntStream.rangeClosed(2, 1000003).filter(p -> !comp[p]).mapToLong(p -> (Integer) (int) Math.min(p - 1, x / y) instanceof Integer tt
                        ? IntStream.rangeClosed(1, (mx + p - 1) / p).mapToLong(b -> y * ((long) (cnt[b * p] - cnt[b * p - tt - 1]) * b * p - (sm[b * p] - sm[b * p - tt - 1])) + x * (cnt[b * p - tt - 1] - cnt[b * p - p])).sum() : 0).min().getAsLong() : "");
    }
}
