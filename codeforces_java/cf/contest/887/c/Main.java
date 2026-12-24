import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : x == 45 ? (ps[3] = 1) < 0 : ps[2] == 1 && ((o[ps[0]++] = ps[3] == 1 ? -ps[1] : ps[1]) | (ps[1] = 0) | (ps[2] = 0) | (ps[3] = 0)) < 0).count() >= 0
                && new int[]{5, 6, 7, 8, 17, 18, 19, 20, 21, 22, 23, 24, 13, 14, 15, 16,
                        2, 4, 1, 3, 6, 8, 5, 7, 10, 12, 9, 11, 21, 23, 22, 24,
                        3, 4, 1, 2, 14, 16, 13, 15, 9, 10, 11, 12, 17, 19, 18, 20} instanceof int[] T
                && new int[]{1, 3, 4, 5, 2, 6} instanceof int[] ax
                ? (IntStream.range(0, 3).anyMatch(a -> IntStream.of(ax[2 * a], ax[2 * a + 1]).allMatch(b -> IntStream.rangeClosed(1, 3).allMatch(k -> o[4 * b - 4 + k] == o[4 * b - 4]))
                        && IntStream.of(1, 3).anyMatch(d -> IntStream.range(0, 4).allMatch(j -> o[T[16 * a + 4 * j + 2] - 1] == o[T[16 * a + 4 * j + 3] - 1] && o[T[16 * a + 4 * j + 3] - 1] == o[T[16 * a + 4 * ((j + d) % 4)] - 1]
                                && o[T[16 * a + 4 * ((j + d) % 4)] - 1] == o[T[16 * a + 4 * ((j + d) % 4) + 1] - 1]))) ? "YES" : "NO") : "");
    }
}
