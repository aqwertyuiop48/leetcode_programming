
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : x == 45 ? (ps[3] = 1) < 0 : ps[2] == 1 && ((o[ps[0]++] = ps[3] == 1 ? -ps[1] : ps[1]) | (ps[1] = 0) | (ps[2] = 0) | (ps[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && (Long) 1000000007L instanceof Long p
                && (Integer) IntStream.range(0, n).map(i -> o[1 + i]).max().getAsInt() instanceof Integer mx && (Long) (long) IntStream.range(0, n).map(i -> o[1 + i]).sum() instanceof Long S
                && new long[mx + 2] instanceof long[] f && new long[2] instanceof long[] hh
                && ((LongUnaryOperator) (v -> (hh[0] = 1) == 1 && (hh[1] = v % p) >= 0 && IntStream.range(0, 30).allMatch(b -> ((((p - 2) >> b) & 1) == 0 || (hh[0] = hh[0] * hh[1] % p) > 0) && (hh[1] = hh[1] * hh[1] % p) >= 0) ? hh[0] : 0)) instanceof LongUnaryOperator inv
                && (f[1] = (S - 1) * (S - 1) % p * inv.applyAsLong(S) % p) >= 0
                && IntStream.range(1, mx).allMatch(x -> (f[x + 1] = ((2 * f[x] - f[x - 1] - (S - 1) * inv.applyAsLong(S - x) % p) % p + 2 * p) % p) >= 0)
                ? IntStream.range(0, n).mapToLong(i -> f[o[1 + i]]).sum() % p : "");
    }
}
