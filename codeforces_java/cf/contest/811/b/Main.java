import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0
                        : ps[2] == 1 && ((o[ps[0]++] = ps[1]) | (ps[1] = 0) | (ps[2] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && (Integer) o[1] instanceof Integer m
                && Arrays.copyOfRange(o, 2, n + 2) instanceof int[] a && (Integer) (n / 64 + 1) instanceof Integer nb && new int[n + 2] instanceof int[] blk
                && IntStream.range(0, n).allMatch(p -> (blk[a[p]] = p / 64) >= 0) && new int[(nb + 1) * (n + 1)] instanceof int[] cum
                && IntStream.range(0, nb + 1).allMatch(b -> IntStream.rangeClosed(1, n).allMatch(u -> (cum[b * (n + 1) + u] = cum[b * (n + 1) + u - 1] + (blk[u] < b ? 1 : 0)) >= 0))
                ? IntStream.range(0, m).mapToObj(i -> (Integer) (o[2 + n + 3 * i] - 1) instanceof Integer L && (Integer) o[3 + n + 3 * i] instanceof Integer R && (Integer) o[4 + n + 3 * i] instanceof Integer x
                        && (Integer) a[x - 1] instanceof Integer v && (Integer) ((L + 63) / 64) instanceof Integer bl && (Integer) (R / 64) instanceof Integer br
                        && (bl < br ? cum[br * (n + 1) + v - 1] - cum[bl * (n + 1) + v - 1] + Arrays.stream(a, L, bl * 64).filter(e -> e < v).count() + Arrays.stream(a, br * 64, R).filter(e -> e < v).count()
                                : Arrays.stream(a, L, R).filter(e -> e < v).count()) == x - 1 - L ? "Yes" : "No")
                        .collect(Collectors.joining("\n")) : "");
    }
}
