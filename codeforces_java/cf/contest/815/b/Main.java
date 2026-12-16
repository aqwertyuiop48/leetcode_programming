import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : x == 45 ? (ps[3] = 1) < 0 : ps[2] == 1 && ((o[ps[0]++] = ps[3] == 1 ? -ps[1] : ps[1]) | (ps[1] = 0) | (ps[2] = 0) | (ps[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && (Long) 1000000007L instanceof Long P
                && (Integer) (n % 2 == 1 && n > 1 ? n - 1 : n) instanceof Integer m
                && (Integer) (m / 2 + 2) instanceof Integer H
                && new long[H] instanceof long[] fa && new long[H] instanceof long[] inv && new long[H] instanceof long[] ifa && (fa[0] = 1) > 0 && (inv[1] = 1) > 0 && (ifa[0] = 1) > 0
                && IntStream.range(1, H).allMatch(i -> (fa[i] = fa[i - 1] * i % P) > 0 && (i < 2 || (inv[i] = (P - P / i * inv[(int) (P % i)] % P) % P) > 0) && (ifa[i] = ifa[i - 1] * inv[i] % P) > 0)
                ? n == 1 ? (Object) o[1] : (Object) ((IntStream.range(0, m).mapToLong(i -> ((n % 2 == 1 ? (i % 2 == 0 ? o[1 + i] + o[2 + i] : o[1 + i] - o[2 + i]) : o[1 + i]) % P + P) % P
                        * (fa[m / 2 - 1] * ifa[i / 2] % P * ifa[m / 2 - 1 - i / 2] % P) % P * (m % 4 == 0 && i % 2 == 1 ? P - 1 : 1) % P).sum() % P)) : "");
    }
}
