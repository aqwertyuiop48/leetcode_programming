import java.math.*;
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new long[raw.length / 2 + 8] instanceof long[] o && new long[4] instanceof long[] ps && new int[1] instanceof int[] pc && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : x == 45 ? (ps[3] = 1) < 0 : ps[2] == 1 && ((o[pc[0]++] = ps[3] == 1 ? -ps[1] : ps[1]) | (ps[1] = 0) | (ps[2] = 0) | (ps[3] = 0)) < 0).count() >= 0 && (Integer) (int) o[0] instanceof Integer n && (Long) o[1] instanceof Long cc
                && new long[2 * n + 2] instanceof long[] pa && new long[2 * n + 2] instanceof long[] pb
                && IntStream.rangeClosed(1, n).filter(k -> (pa[k] = pa[k - 1] + o[2 + 2 * (k - 1)]) >= 0 && (pb[k] = pb[k - 1] + (k < n ? o[3 + 2 * (k - 1)] : 0)) >= 0).count() >= 0
                && new long[n + 2] instanceof long[] s && new long[n + 2] instanceof long[] gv && new int[n + 2] instanceof int[] dq && new int[4] instanceof int[] st
                && IntStream.rangeClosed(1, n).filter(j -> (Long) (pa[j] + pb[j - 1]) instanceof Long u && (gv[j] = s[j - 1] - pa[j - 1] - pb[j - 1]) < Long.MAX_VALUE
                        && (st[2] < st[3] && gv[dq[st[3] - 1]] <= gv[j] ? IntStream.range(0, n + 2).anyMatch(z -> !(st[2] < st[3] && gv[dq[st[3] - 1]] <= gv[j] && --st[3] >= 0)) : true)
                        && (dq[st[3]++] = j) > 0
                        && (st[0] < j && u - pa[st[0]] - pb[st[0]] >= cc ? IntStream.range(0, n + 2).anyMatch(z -> !(st[0] < j && u - pa[st[0]] - pb[st[0]] >= cc && ++st[0] > 0)) : true)
                        && (st[2] < st[3] && dq[st[2]] <= st[0] ? IntStream.range(0, n + 2).anyMatch(z -> !(st[2] < st[3] && dq[st[2]] <= st[0] && ++st[2] > 0)) : true)
                        && (s[j] = Math.max(s[j - 1], Math.max(st[0] >= 1 ? cc + s[st[0] - 1] : 0, st[2] < st[3] ? u + gv[dq[st[2]]] : 0))) >= 0).count() >= 0
                ? (Object) s[n] : "");
    }
}
