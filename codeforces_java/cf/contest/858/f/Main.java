import java.math.*;
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : x == 45 ? (ps[3] = 1) < 0 : ps[2] == 1 && ((o[ps[0]++] = ps[3] == 1 ? -ps[1] : ps[1]) | (ps[1] = 0) | (ps[2] = 0) | (ps[3] = 0)) < 0).count() >= 0 && (Integer) o[0] instanceof Integer n && (Integer) o[1] instanceof Integer m
                && new int[n + 1] instanceof int[] head && new int[2 * m] instanceof int[] nx && new int[2 * m] instanceof int[] to
                && IntStream.range(0, n + 1).filter(i -> (head[i] = -1) < 0).count() >= 0
                && IntStream.range(0, 2 * m).filter(h -> ((to[h] = o[2 + (h ^ 1) % 2 + h / 2 * 2 ]) | (nx[h] = head[o[2 + h % 2 + h / 2 * 2]]) | (head[o[2 + h % 2 + h / 2 * 2]] = h)) != 0).count() >= 0
                && new int[n + 1] instanceof int[] par && new int[n + 1] instanceof int[] pend && new int[n + 1] instanceof int[] stk
                && new boolean[n + 1] instanceof boolean[] vis && new boolean[m] instanceof boolean[] used && new int[3] instanceof int[] st
                && new StringBuilder() instanceof StringBuilder sb
                && (st[1] = 1) > 0
                && new IntBinaryOperator[1] instanceof IntBinaryOperator[] add
                && ((add[0] = (v, u) -> pend[v] == 0 ? pend[v] = u
                        : sb.append(pend[v]).append(' ').append(v).append(' ').append(u).append('\n').length() + st[2]++ + (pend[v] = 0)) != null)
                && (IntStream.range(0, 2 * m + 3 * n + 10).anyMatch(z -> !(st[0] > 0
                        ? ((Integer) stk[st[0] - 1] instanceof Integer v
                                && (head[v] >= 0
                                        ? ((Integer) head[v] instanceof Integer h && (head[v] = nx[h]) >= -1
                                                && (used[h >> 1] || ((used[h >> 1] = true)
                                                        && (vis[to[h]] ? add[0].applyAsInt(v, to[h]) >= 0
                                                                : (vis[to[h]] = true) && (par[to[h]] = v) > 0 && (stk[st[0]++] = to[h]) > 0))))
                                        : (st[0]-- > 0 && (Integer) par[v] instanceof Integer p
                                                && (p > 0 ? (pend[v] != 0
                                                        ? sb.append(pend[v]).append(' ').append(v).append(' ').append(p).append('\n').length() > 0 && st[2]++ >= 0
                                                        : add[0].applyAsInt(p, v) >= 0) : true))))
                        : IntStream.rangeClosed(st[1], n).filter(r -> !vis[r]).findFirst() instanceof OptionalInt rr && rr.isPresent()
                                && (st[1] = rr.getAsInt() + 1) > 0 && (vis[rr.getAsInt()] = true) && (stk[st[0]++] = rr.getAsInt()) >= 0)) || true)
                ? st[2] + "\n" + sb : "");
    }
}
