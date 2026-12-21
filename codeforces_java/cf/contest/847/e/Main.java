
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : x == 45 ? (ps[3] = 1) < 0 : ps[2] == 1 && ((o[ps[0]++] = ps[3] == 1 ? -ps[1] : ps[1]) | (ps[1] = 0) | (ps[2] = 0) | (ps[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && new String(raw).trim().split("\\s+")[1] instanceof String s
                && new int[n + 1] instanceof int[] cnt && new int[8] instanceof int[] h
                && IntStream.range(0, n).allMatch(i -> (cnt[i + 1] = cnt[i] + (s.charAt(i) == '*' ? 1 : 0)) >= 0)
                && (Integer) cnt[n] instanceof Integer m
                && IntStream.range(0, n).filter(i -> s.charAt(i) == '*').toArray() instanceof int[] star
                && IntStream.range(0, n).filter(i -> s.charAt(i) == 'P').toArray() instanceof int[] pk
                && ((IntPredicate) (T -> (h[3] = 0) == 0 && IntStream.range(0, pk.length).allMatch(pi -> (h[4] = pk[pi]) >= 0
                        && (h[3] >= m || star[h[3]] >= h[4]
                                ? (h[5] = h[4] + T) > -1
                                : (h[6] = h[4] - star[h[3]]) <= T && (h[5] = h[4] + Math.max((T - h[6]) / 2, T - 2 * h[6])) > -1)
                        && (h[3] = Math.max(h[3], cnt[Math.min(n, h[5] + 1)])) >= 0) && h[3] >= m)) instanceof IntPredicate chk
                && (h[0] = 0) == 0 && (h[1] = 2 * n + 2) > 0
                && (IntStream.range(0, 24).anyMatch(z -> h[0] >= h[1] || ((h[2] = (h[0] + h[1]) / 2) >= 0 && (chk.test(h[2]) ? (h[1] = h[2]) : (h[0] = h[2] + 1)) < 0)) || true)
                ? h[0] : "");
    }
}
