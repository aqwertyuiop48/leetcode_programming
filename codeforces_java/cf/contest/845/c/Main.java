import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : x == 45 ? (ps[3] = 1) < 0 : ps[2] == 1 && ((o[ps[0]++] = ps[3] == 1 ? -ps[1] : ps[1]) | (ps[1] = 0) | (ps[2] = 0) | (ps[3] = 0)) < 0).count() >= 0

                && (Integer) o[0] instanceof Integer n
                && IntStream.concat(IntStream.range(0, n).map(i -> 2 * o[1 + 2 * i]), IntStream.range(0, n).map(i -> 2 * o[2 + 2 * i] + 1)).sorted().toArray() instanceof int[] ev
                && new int[2] instanceof int[] w
                ? IntStream.range(0, 2 * n).allMatch(i -> (w[0] += (ev[i] & 1) == 0 ? 1 : -1) < 3) ? "YES" : "NO" : "");
    }
}
