
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 2] instanceof int[] o && new int[4] instanceof int[] st
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((st[1] = st[1] * 10 + x - 48) | (st[2] = 1)) < 0 : x == 45 ? (st[3] = 1) < 0 : st[2] == 1 && ((o[st[0]++] = st[3] == 1 ? -st[1] : st[1]) | (st[1] = 0) | (st[2] = 0) | (st[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer h && (Integer) o[1] instanceof Integer w && (Integer) o[2] instanceof Integer n
                && (Integer) Integer.highestOneBit(2 * w + 1) instanceof Integer SZ && new int[2 * SZ] instanceof int[] tr && new int[w + 2 * n + 1] instanceof int[] eh && new int[w + 2 * n + 1] instanceof int[] ec && new int[w + 2 * n + 1] instanceof int[] en
                && new int[SZ] instanceof int[] top && new int[]{0, 0, 0, w} instanceof int[] q
                && IntStream.of(0).peek(z -> Arrays.fill(tr, Integer.MAX_VALUE)).sum() == 0
                && IntStream.range(0, w).allMatch(c -> (eh[c + 1] = h + 1) + (ec[c + 1] = 1) + (top[c] = c + 1) + (tr[SZ + c] = h + 1) > 0)
                && IntStream.iterate(SZ - 1, i -> i >= 1, i -> i - 1).allMatch(i -> (tr[i] = Math.min(tr[2 * i], tr[2 * i + 1])) > 0)
                && new IntUnaryOperator[1] instanceof IntUnaryOperator[] F
                && new int[2 * SZ] instanceof int[] lo && new int[2 * SZ] instanceof int[] hi && IntStream.range(1, 2 * SZ).allMatch(nd -> (lo[nd] = (nd - Integer.highestOneBit(nd)) * (SZ / Integer.highestOneBit(nd))) + (hi[nd] = lo[nd] + SZ / Integer.highestOneBit(nd) - 1) >= 0)
                && (F[0] = nd -> tr[nd] > q[2] || lo[nd] > q[1] || hi[nd] < q[0] ? 0
                        : nd >= SZ ? (int) (IntStream.iterate(0, z -> top[nd - SZ] != 0 && eh[top[nd - SZ]] <= q[2], z -> z).mapToLong(z -> ec[top[nd - SZ]] + 0 * (top[nd - SZ] = en[top[nd - SZ]])).sum() % 1000000007)
                                + 0 * (tr[nd] = top[nd - SZ] == 0 ? Integer.MAX_VALUE : eh[top[nd - SZ]])
                        : (F[0].applyAsInt(2 * nd) + F[0].applyAsInt(2 * nd + 1)) % 1000000007 + 0 * (tr[nd] = Math.min(tr[2 * nd], tr[2 * nd + 1]))) != null
                && new IntBinaryOperator[1] instanceof IntBinaryOperator[] P
                && (P[0] = (c, cnt) -> (eh[++q[3]] = q[2]) * 0 + (ec[q[3]] = cnt) * 0 + (en[q[3]] = top[c]) * 0 + (top[c] = q[3]) * 0 + (tr[SZ + c] = eh[q[3]]) * 0
                        + IntStream.iterate((SZ + c) / 2, i -> i >= 1, i -> i / 2).map(i -> tr[i] = Math.min(tr[2 * i], tr[2 * i + 1])).sum() * 0) != null
                && IntStream.range(0, n).mapToLong(i -> -((long) o[3 + 4 * i] << 20 | i)).sorted().mapToInt(x -> (int) (-x & 1048575)).allMatch(b -> (q[0] = o[4 + 4 * b] - 1) + (q[1] = o[5 + 4 * b] - 1) + (q[2] = o[3 + 4 * b] + o[6 + 4 * b]) >= 0
                        && (Integer) F[0].applyAsInt(1) instanceof Integer S && (q[2] = o[3 + 4 * b]) >= 0
                        && (q[0] == 0 ? P[0].applyAsInt(q[1] + 1, (int) (2L * S % 1000000007)) : q[1] == w - 1 ? P[0].applyAsInt(q[0] - 1, (int) (2L * S % 1000000007)) : P[0].applyAsInt(q[0] - 1, S) + P[0].applyAsInt(q[1] + 1, S)) == 0)
                ? IntStream.range(0, w).mapToLong(c -> IntStream.iterate(top[c], e -> e != 0, e -> en[e]).mapToLong(e -> ec[e]).sum()).sum() % 1000000007 : "");
    }
}
