import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new long[raw.length / 2 + 2] instanceof long[] o && new long[4] instanceof long[] st
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((st[1] = st[1] * 10 + x - 48) + (st[2] = 1)) < 0 : x == 45 ? (st[3] = 1) < 0 : st[2] == 1 && ((o[(int) st[0]++] = st[3] == 1 ? -st[1] : st[1]) + (st[1] = 0) + (st[2] = 0) + (st[3] = 0)) < 0).count() >= 0
                && (Integer) (int) o[0] instanceof Integer n && (Integer) (int) o[1] instanceof Integer M && (Long) (o[2] % o[3]) instanceof Long a && (Long) o[3] instanceof Long Q
                && new long[1000300] instanceof long[] pw && (pw[0] = 1) == 1 && IntStream.range(1, 1000300).allMatch(e -> (pw[e] = pw[e - 1] * a % Q) >= 0)
                && (Integer) IntStream.range(1, 1000300).filter(e -> pw[e] == 1).findFirst().getAsInt() instanceof Integer p
                && new long[n + 2] instanceof long[] inv && (inv[1] = 1) == 1 && IntStream.range(2, n + 1).allMatch(i -> (inv[i] = (p - (p / i) * inv[p % i] % p) % p) >= 0)
                && (Integer) (M % p) instanceof Integer m && new long[n] instanceof long[] sm && new long[]{1} instanceof long[] cc && (sm[0] = 1) == 1
                && IntStream.range(1, n).allMatch(j -> (cc[0] = cc[0] * (m - j + 1) % p * inv[j] % p) >= 0 && (sm[j] = (sm[j - 1] + cc[0]) % p) >= 0)
                ? IntStream.range(0, n).mapToObj(i -> String.valueOf(pw[(int) sm[n - 1 - i]])).collect(Collectors.joining(" ")) : "");
    }
}
