import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : x == 45 ? (ps[3] = 1) < 0 : ps[2] == 1 && ((o[ps[0]++] = ps[3] == 1 ? -ps[1] : ps[1]) | (ps[1] = 0) | (ps[2] = 0) | (ps[3] = 0)) < 0).count() >= 0

                && (Integer) o[0] instanceof Integer n && (Integer) o[1] instanceof Integer m && new int[1 << 20] instanceof int[] c
                && IntStream.range(0, n).allMatch(i -> (c[(1 << 19) + o[2 + i]] = 1) > 0)
                && IntStream.range(1, 1 << 19).map(i -> (1 << 19) - i).allMatch(i -> (c[i] = c[2 * i] + c[2 * i + 1]) >= 0)
                && new int[4] instanceof int[] w
                ? IntStream.range(0, m).map(q -> (w[0] ^= o[2 + n + q]) >= 0 && (w[1] = 0) == 0 && (w[2] = 1) > 0
                        && IntStream.range(0, 19).map(k -> 18 - k).allMatch(b -> (w[3] = 2 * w[2] + (w[0] >> b & 1)) > 0
                                && (c[w[3]] == 1 << b ? (w[1] |= 1 << b) > 0 && (w[2] = w[3] ^ 1) > 0 : (w[2] = w[3]) > 0)) ? w[1] : w[1])
                        .mapToObj(String::valueOf).collect(Collectors.joining("\n")) : "");
    }
}
