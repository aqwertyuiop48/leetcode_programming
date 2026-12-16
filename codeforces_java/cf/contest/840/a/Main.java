import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : x == 45 ? (ps[3] = 1) < 0 : ps[2] == 1 && ((o[ps[0]++] = ps[3] == 1 ? -ps[1] : ps[1]) | (ps[1] = 0) | (ps[2] = 0) | (ps[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && Arrays.stream(o, 1, 1 + n).sorted().toArray() instanceof int[] a
                && IntStream.range(0, n).mapToLong(i -> o[1 + n + i] * (1L << 20) + (n - 1 - i)).sorted().toArray() instanceof long[] key && new int[n] instanceof int[] res
                && IntStream.range(0, n).allMatch(r -> (res[n - 1 - (int) (key[r] & ((1 << 20) - 1))] = a[n - 1 - r]) > 0)
                ? IntStream.of(res).mapToObj(String::valueOf).collect(Collectors.joining(" ")) : "");
    }
}
