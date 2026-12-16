import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : x == 45 ? (ps[3] = 1) < 0 : ps[2] == 1 && ((o[ps[0]++] = ps[3] == 1 ? -ps[1] : ps[1]) | (ps[1] = 0) | (ps[2] = 0) | (ps[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && (Integer) o[1] instanceof Integer m && (Integer) (m + 1) instanceof Integer w
                && (Integer) IntStream.range(0, raw.length).filter(i -> raw[i] == 10).findFirst().getAsInt() instanceof Integer nl
                && new int[n * (m + 2)] instanceof int[] g && new int[1] instanceof int[] gc
                && IntStream.range(nl, raw.length).filter(i -> raw[i] == 48 || raw[i] == 49).allMatch(i -> (g[gc[0]++] = raw[i] - 48) >= 0)
                && ((IntUnaryOperator) f -> IntStream.range(0, m + 2).filter(j -> g[(n - 1 - f) * (m + 2) + j] == 1).max().orElse(0)) instanceof IntUnaryOperator rt
                && ((IntUnaryOperator) f -> IntStream.range(0, m + 2).filter(j -> g[(n - 1 - f) * (m + 2) + j] == 1).min().orElse(w)) instanceof IntUnaryOperator lt
                && (Integer) IntStream.range(0, n).filter(f -> rt.applyAsInt(f) > 0).max().orElse(-1) instanceof Integer top
                && new int[]{0, 1 << 28, 0, 0} instanceof int[] d
                && IntStream.range(0, top).allMatch(f -> (d[2] = Math.min(d[0] + Math.min(2 * rt.applyAsInt(f), 2 * w), d[1] + w) + 1) > 0
                        && (d[3] = Math.min(d[1] + Math.min(2 * (w - lt.applyAsInt(f)), 2 * w), d[0] + w) + 1) > 0 && (d[0] = d[2]) > 0 && (d[1] = d[3]) > 0)
                && (Integer) (top < 0 ? 0 : Math.min(d[0] + rt.applyAsInt(top), d[1] + w - lt.applyAsInt(top))) instanceof Integer res ? res : "");
    }
}
