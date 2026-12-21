
import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 2] instanceof int[] o && new int[4] instanceof int[] st
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((st[1] = st[1] * 10 + x - 48) | (st[2] = 1)) < 0 : x == 45 ? (st[3] = 1) < 0 : st[2] == 1 && ((o[st[0]++] = st[3] == 1 ? -st[1] : st[1]) | (st[1] = 0) | (st[2] = 0) | (st[3] = 0)) < 0).count() >= 0
                && new long[10000002] instanceof long[] c && new long[1] instanceof long[] r
                && IntStream.range(0, o[0]).allMatch(i -> ++c[o[2 + i]] > 0)
                ? IntStream.iterate(10000000, x -> x >= 1, x -> x - 1).filter(x -> (r[0] += c[x] + (2 * x + 1 < 10000002 ? c[2 * x] + c[2 * x + 1] : 0)) >= 0
                        && (2 * x + 1 >= 10000002 || (c[x] += 2 * c[2 * x] + c[2 * x + 1]) + (c[x + 1] += c[2 * x + 1]) >= 0) && r[0] >= o[1]).findFirst().orElse(IntStream.range(0, o[0]).mapToLong(i -> o[2 + i]).sum() >= o[1] ? 1 : -1) : "");
    }
}
