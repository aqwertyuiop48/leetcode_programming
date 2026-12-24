import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : x == 45 ? (ps[3] = 1) < 0 : ps[2] == 1 && ((o[ps[0]++] = ps[3] == 1 ? -ps[1] : ps[1]) | (ps[1] = 0) | (ps[2] = 0) | (ps[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && (Integer) (n + 1 - (n & 1)) instanceof Integer m
                && IntStream.range(0, m).mapToLong(i -> i < n ? o[1 + i] : 0).sorted().toArray() instanceof long[] a
                && new long[m + 2] instanceof long[] q && new int[]{0, 0, 0} instanceof int[] st
                && ((LongSupplier) () -> (st[0] < m && (st[1] >= st[2] || a[st[0]] <= q[st[1]])) ? a[st[0]++] : q[st[1]++]) instanceof LongSupplier pop
                ? (Object) IntStream.range(0, n == 1 ? 0 : (m - 1) / 2).mapToLong(z -> pop.getAsLong() + pop.getAsLong() + pop.getAsLong()).map(s -> (q[st[2]++] = s)).sum() : "");
    }
}
