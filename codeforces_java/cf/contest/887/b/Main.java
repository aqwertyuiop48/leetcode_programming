import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : x == 45 ? (ps[3] = 1) < 0 : ps[2] == 1 && ((o[ps[0]++] = ps[3] == 1 ? -ps[1] : ps[1]) | (ps[1] = 0) | (ps[2] = 0) | (ps[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && new boolean[30] instanceof boolean[] hv
                && IntStream.range(0, 6 * n).filter(t -> (hv[t / 6 * 10 + o[1 + t]] = true)).count() >= 0
                ? (Object) (IntStream.rangeClosed(1, 1000).filter(k -> !(k < 10 ? IntStream.range(0, n).anyMatch(a -> hv[a * 10 + k])
                        : k < 100 ? IntStream.range(0, n).anyMatch(a -> hv[a * 10 + k / 10] && IntStream.range(0, n).anyMatch(b -> b != a && hv[b * 10 + k % 10]))
                        : IntStream.range(0, n).anyMatch(a -> hv[a * 10 + k / 100] && IntStream.range(0, n).anyMatch(b -> b != a && hv[b * 10 + k / 10 % 10] && IntStream.range(0, n).anyMatch(c -> c != a && c != b && hv[c * 10 + k % 10]))))).findFirst().orElse(1000) - 1) : "");
    }
}
