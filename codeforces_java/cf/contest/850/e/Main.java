
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : x == 45 ? (ps[3] = 1) < 0 : ps[2] == 1 && ((o[ps[0]++] = ps[3] == 1 ? -ps[1] : ps[1]) | (ps[1] = 0) | (ps[2] = 0) | (ps[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && (Long) 1000000007L instanceof Long p && new String(raw).trim().split("\\s+")[1] instanceof String s && (Integer) (1 << n) instanceof Integer N
                && new int[N] instanceof int[] H && IntStream.range(0, N).allMatch(i -> (H[i] = s.charAt(i) == '1' ? 1 : -1) != 0)
                && IntStream.range(0, n).allMatch(lv -> (Integer) (1 << lv) instanceof Integer hh
                        && IntStream.range(0, N / 2).allMatch(j -> (H[(((j >> lv) << (lv + 1)) | (j & (hh - 1))) + hh] = H[((j >> lv) << (lv + 1)) | (j & (hh - 1))] - H[(((j >> lv) << (lv + 1)) | (j & (hh - 1))) + hh]) != Integer.MIN_VALUE
                                && (H[((j >> lv) << (lv + 1)) | (j & (hh - 1))] = 2 * H[((j >> lv) << (lv + 1)) | (j & (hh - 1))] - H[(((j >> lv) << (lv + 1)) | (j & (hh - 1))) + hh]) != Integer.MIN_VALUE))
                && new long[n + 1] instanceof long[] pw && (pw[0] = 1) == 1 && IntStream.rangeClosed(1, n).allMatch(i -> (pw[i] = pw[i - 1] * 3 % p) > 0)
                && (Long) (long) LongStream.range(0, N).map(t -> ((long) H[(int) t] * H[(int) t] % p) * pw[n - Long.bitCount(t)] % p * (Long.bitCount(t) % 2 == 0 ? 1 : p - 1) % p).sum() instanceof Long sum
                && (Long) ((p + 1) / 2) instanceof Long inv2
                && (Long) LongStream.range(0, n).reduce(1, (a, b) -> a * inv2 % p) instanceof Long invN
                && (Long) LongStream.range(0, n).reduce(1, (a, b) -> a * 6 % p) instanceof Long six
                ? 3 * ((six - sum % p * invN % p + p) % p) % p * inv2 % p * inv2 % p : "");
    }
}
