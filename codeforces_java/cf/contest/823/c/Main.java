import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new long[raw.length / 2 + 8] instanceof long[] o && new int[2] instanceof int[] ps && new long[1] instanceof long[] v
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((v[0] = v[0] * 10 + x - 48) | (ps[1] = 1)) < 0 : ps[1] == 1 && ((o[ps[0]++] = v[0]) | (v[0] = 0) | (ps[1] = 0)) < 0).count() >= 0
                && (Integer) (int) o[0] instanceof Integer n && (Long) o[1] instanceof Long k
                && (Long) IntStream.range(0, n).mapToLong(i -> o[2 + i]).sum() instanceof Long sa
                && (Integer) 31623 instanceof Integer D0 && new long[1] instanceof long[] ans
                && IntStream.rangeClosed(1, D0).allMatch(d -> (IntStream.range(0, n).mapToLong(i -> (o[2 + i] + d - 1) / d).sum() * d - sa <= k ? ans[0] = d : 0) >= 0)
                && IntStream.range(0, n).flatMap(i -> IntStream.rangeClosed(1, (int) ((o[2 + i] - 1) / (D0 + 1))).map(j -> (int) ((o[2 + i] - 1) / j + 1))).sorted().toArray() instanceof int[] ev
                && new long[]{D0 + 1, IntStream.range(0, n).mapToLong(i -> (o[2 + i] + D0) / (D0 + 1)).sum(), 0, 0} instanceof long[] st
                && IntStream.range(0, ev.length).allMatch(q -> ((ev[q] > st[0] && (st[3] = Math.min(ev[q] - 1, (k + sa) / st[1])) >= st[0] ? (ans[0] = Math.max(ans[0], st[3])) : 0) >= 0)
                        && st[1]-- > 0 && (st[0] = Math.max(st[0], ev[q])) > 0)
                && (ans[0] = Math.max(ans[0], (k + sa) / st[1] >= st[0] ? (k + sa) / st[1] : 0)) >= 0
                ? ans[0] : "");
    }
}
