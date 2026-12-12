import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 2] instanceof int[] o && new int[4] instanceof int[] st
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((st[1] = st[1] * 10 + x - 48) | (st[2] = 1)) < 0 : x == 45 ? (st[3] = 1) < 0 : st[2] == 1 && ((o[st[0]++] = st[3] == 1 ? -st[1] : st[1]) | (st[1] = 0) | (st[2] = 0) | (st[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && new boolean[n + 1] instanceof boolean[] isCh
                && IntStream.rangeClosed(1, n).allMatch(v -> (o[3 * v - 1] < 0 || (isCh[o[3 * v - 1]] = true)) && (o[3 * v] < 0 || (isCh[o[3 * v]] = true)))
                && (Integer) IntStream.rangeClosed(1, n).filter(v -> !isCh[v]).findFirst().getAsInt() instanceof Integer root
                && new HashSet<Integer>() instanceof HashSet<Integer> good && new int[3 * n + 9] instanceof int[] stk && new int[]{0} instanceof int[] sp
                && (stk[sp[0]++] = root) > 0 && (stk[sp[0]++] = Integer.MIN_VALUE) <= 0 && (stk[sp[0]++] = Integer.MAX_VALUE) > 0
                && IntStream.iterate(0, z -> sp[0] > 0, z -> z).allMatch(z -> (Integer) stk[--sp[0]] instanceof Integer hi && (Integer) stk[--sp[0]] instanceof Integer lo && (Integer) stk[--sp[0]] instanceof Integer v
                        && (Integer) o[3 * v - 2] instanceof Integer val
                        && (val < lo || val > hi || good.add(val))
                        && (o[3 * v - 1] < 0 || (stk[sp[0]++] = o[3 * v - 1]) > 0 && (stk[sp[0]++] = lo) <= Integer.MAX_VALUE && (stk[sp[0]++] = Math.min(hi, val - 1)) <= Integer.MAX_VALUE)
                        && (o[3 * v] < 0 || (stk[sp[0]++] = o[3 * v]) > 0 && (stk[sp[0]++] = Math.max(lo, val + 1)) <= Integer.MAX_VALUE && (stk[sp[0]++] = hi) <= Integer.MAX_VALUE))
                ? IntStream.rangeClosed(1, n).filter(v -> !good.contains(o[3 * v - 2])).count() : "");
    }
}
