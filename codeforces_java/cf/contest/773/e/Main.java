
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 4] instanceof int[] o && new int[4] instanceof int[] ps
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : x == 45 ? (ps[3] = 1) < 0 : ps[2] == 1 && ((o[ps[0]++] = ps[3] == 1 ? -ps[1] : ps[1]) | (ps[1] = 0) | (ps[2] = 0) | (ps[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n
                && (Integer) (1 << 20) instanceof Integer SZ
                && new int[2 * SZ] instanceof int[] mn && new int[SZ] instanceof int[] ad
                && new int[1000002] instanceof int[] c
                && new int[]{0, -1, 0} instanceof int[] st
                && new int[5] instanceof int[] q
                && new StringBuilder() instanceof StringBuilder sb
                && IntStream.range(0, SZ).allMatch(i -> (mn[SZ + i] = i - 500000) > Integer.MIN_VALUE)
                && IntStream.range(1, SZ).map(i -> SZ - i).allMatch(i -> (mn[i] = Math.min(mn[2 * i], mn[2 * i + 1])) > Integer.MIN_VALUE)
                && IntStream.range(0, n).allMatch(k ->
                        (Integer) (o[1 + k] + 500000 + SZ) instanceof Integer lf
                                && ++c[lf - SZ] > 0
                                && (o[1 + k] > st[1] || ++st[2] > 0)
                                && (q[0] = lf) > 0 && (q[1] = 2 * SZ) > 0
                                && IntStream.range(1, 22).allMatch(i ->
                                        (q[0] >= q[1] || (((q[0] & 1) == 0 || (mn[q[0]] -= 1) > Integer.MIN_VALUE && (q[0] >= SZ || (ad[q[0]] -= 1) > Integer.MIN_VALUE) && ++q[0] > 0)
                                                && (q[0] >>= 1) >= 0 && (q[1] >>= 1) >= 0))
                                                && (mn[lf >> i] = Math.min(mn[2 * (lf >> i)], mn[2 * (lf >> i) + 1]) + ad[lf >> i]) > Integer.MIN_VALUE)
                                && (st[2] < st[0] + 1 || ++st[0] > 0 && (st[2] -= c[st[1] + 500000]) > Integer.MIN_VALUE && --st[1] > Integer.MIN_VALUE)
                                && (Integer) (500000 - st[0] + SZ) instanceof Integer ql
                                && (q[3] = 0) == 0 && (q[4] = Integer.MAX_VALUE) > 0
                                && IntStream.range(0, 20).allMatch(t -> (Integer) (20 - t) instanceof Integer j
                                        && (q[3] += ad[ql >> j]) > Integer.MIN_VALUE
                                        && ((((ql >> (j - 1)) & 1) == 1 || (q[4] = Math.min(q[4], mn[(ql >> (j - 1)) + 1] + q[3])) > Integer.MIN_VALUE)))
                                && sb.append(k + 1 + Math.min(q[4], mn[ql] + q[3])).append('\n') != null)
                ? sb.toString() : "");
    }
}
