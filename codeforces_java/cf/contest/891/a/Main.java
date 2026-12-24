import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new long[raw.length / 2 + 2] instanceof long[] o && new long[4] instanceof long[] st
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((st[1] = st[1] * 10 + x - 48) + (st[2] = 1)) < 0 : x == 45 ? (st[3] = 1) < 0 : st[2] == 1 && ((o[(int) st[0]++] = st[3] == 1 ? -st[1] : st[1]) + (st[1] = 0) + (st[2] = 0) + (st[3] = 0)) < 0).count() >= 0
                && Integer.valueOf((int) o[0]) instanceof Integer n && new IntBinaryOperator[1] instanceof IntBinaryOperator[] g && (g[0] = (x, y) -> y == 0 ? x : g[0].applyAsInt(y, x % y)) != null && new long[1] instanceof long[] cur
                && Long.valueOf(IntStream.rangeClosed(1, n).filter(i -> o[i] == 1).count()) instanceof Long ones
                ? ones > 0 ? n - ones : Integer.valueOf(IntStream.rangeClosed(1, n).map(i -> (cur[0] = 0) == 0 ? IntStream.rangeClosed(i, n).filter(j -> (cur[0] = g[0].applyAsInt((int) cur[0], (int) o[j])) == 1).findFirst().orElse(1000000) - i + 1 : 0).min().getAsInt()) instanceof Integer L ? L > 100000 ? -1 : L - 1 + n - 1 : "" : "");
    }
}
