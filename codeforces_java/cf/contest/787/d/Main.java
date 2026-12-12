import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 2] instanceof int[] o && new int[4] instanceof int[] st
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((st[1] = st[1] * 10 + x - 48) | (st[2] = 1)) < 0 : x == 45 ? (st[3] = 1) < 0 : st[2] == 1 && ((o[st[0]++] = st[3] == 1 ? -st[1] : st[1]) | (st[1] = 0) | (st[2] = 0) | (st[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && (Integer) o[1] instanceof Integer q && (Integer) (o[2] - 1) instanceof Integer src
                && (Integer) Integer.highestOneBit(Math.max(2, 2 * n - 1)) instanceof Integer SZ && (Integer) (3 * SZ) instanceof Integer V
                && new int[4 * SZ + 40 * q + 10] instanceof int[] eto && new int[4 * SZ + 40 * q + 10] instanceof int[] enx && new int[4 * SZ + 40 * q + 10] instanceof int[] ew
                && new int[V] instanceof int[] ehd && new int[]{0} instanceof int[] ec && new int[]{0} instanceof int[] ww && new int[]{3} instanceof int[] p
                && IntStream.of(0).peek(z -> Arrays.fill(ehd, -1)).sum() == 0
                && new IntBinaryOperator[1] instanceof IntBinaryOperator[] ADD && new IntUnaryOperator[2] instanceof IntUnaryOperator[] ID
                && (ADD[0] = (u, v) -> (eto[ec[0]] = v) * 0 + (ew[ec[0]] = ww[0]) * 0 + (enx[ec[0]] = ehd[u]) * 0 + (ehd[u] = ec[0]++) * 0) != null
                && (ID[0] = i -> i >= SZ ? i - SZ : SZ + i) != null && (ID[1] = i -> i >= SZ ? i - SZ : 2 * SZ + i) != null
                && IntStream.range(1, SZ).allMatch(i -> ADD[0].applyAsInt(ID[0].applyAsInt(i), ID[0].applyAsInt(2 * i)) + ADD[0].applyAsInt(ID[0].applyAsInt(i), ID[0].applyAsInt(2 * i + 1))
                        + ADD[0].applyAsInt(ID[1].applyAsInt(2 * i), ID[1].applyAsInt(i)) + ADD[0].applyAsInt(ID[1].applyAsInt(2 * i + 1), ID[1].applyAsInt(i)) == 0)
                && IntStream.range(0, q).allMatch(qi -> (Integer) o[p[0]++] instanceof Integer tp
                        && (tp == 1 ? (ww[0] = o[p[0] + 2]) >= 0 && ADD[0].applyAsInt(o[p[0]] - 1, o[p[0] + 1] - 1) == 0 && (p[0] += 3) > 0
                                : (Integer) (o[p[0]] - 1) instanceof Integer v && new int[]{o[p[0] + 1] - 1 + SZ, o[p[0] + 2] + SZ} instanceof int[] lr && (ww[0] = o[p[0] + 3]) >= 0 && (p[0] += 4) > 0
                                        && IntStream.iterate(0, z -> lr[0] < lr[1], z -> z).allMatch(z -> ((lr[0] & 1) == 0 || (tp == 2 ? ADD[0].applyAsInt(v, ID[0].applyAsInt(lr[0]++)) : ADD[0].applyAsInt(ID[1].applyAsInt(lr[0]++), v)) == 0)
                                                && ((lr[1] & 1) == 0 || (tp == 2 ? ADD[0].applyAsInt(v, ID[0].applyAsInt(--lr[1])) : ADD[0].applyAsInt(ID[1].applyAsInt(--lr[1]), v)) == 0)
                                                && (lr[0] >>= 1) >= 0 && (lr[1] >>= 1) >= 0)))
                && new long[V] instanceof long[] dist && new long[ec[0] + 10] instanceof long[] hd && new int[ec[0] + 10] instanceof int[] hv && new int[]{0, 0, 0} instanceof int[] hn
                && IntStream.of(0).peek(z -> Arrays.fill(dist, Long.MAX_VALUE)).sum() == 0 && (dist[src] = 0) == 0
                && new LongUnaryOperator[1] instanceof LongUnaryOperator[] PUSH && new int[]{0} instanceof int[] unused
                && (PUSH[0] = x -> (hd[hn[0]] = x) * 0 + (hv[hn[0]++] = hn[2]) * 0
                        + IntStream.iterate(hn[0] - 1, i -> i > 0 && hd[hn[1] = (i - 1) / 2] > hd[i], i -> hn[1])
                                .map(i -> (int) (hd[i] ^= hd[hn[1]] ^ (hd[hn[1]] = hd[i])) * 0 + (hv[i] ^= hv[hn[1]] ^ (hv[hn[1]] = hv[i])) * 0).sum() * 0) != null
                && (hn[2] = src) >= 0 && PUSH[0].applyAsLong(0) == 0
                && IntStream.iterate(0, z -> hn[0] > 0, z -> z).allMatch(z -> (Long) hd[0] instanceof Long dv && (Integer) hv[0] instanceof Integer u
                        && (hd[0] = hd[--hn[0]]) >= 0 && (hv[0] = hv[hn[0]]) >= 0
                        && IntStream.iterate(0, i -> 2 * i + 1 < hn[0] && hd[hn[1] = 2 * i + 1 + (2 * i + 2 < hn[0] && hd[2 * i + 2] < hd[2 * i + 1] ? 1 : 0)] < hd[i], i -> hn[1])
                                .map(i -> (int) (hd[i] ^= hd[hn[1]] ^ (hd[hn[1]] = hd[i])) * 0 + (hv[i] ^= hv[hn[1]] ^ (hv[hn[1]] = hv[i])) * 0).sum() == 0
                        && (dv > dist[u] || IntStream.iterate(ehd[u], e -> e != -1, e -> enx[e]).filter(e -> dv + ew[e] < dist[eto[e]])
                                .allMatch(e -> (dist[eto[e]] = dv + ew[e]) >= 0 && (hn[2] = eto[e]) >= 0 && PUSH[0].applyAsLong(dist[eto[e]]) == 0)))
                ? IntStream.range(0, n).mapToObj(i -> String.valueOf(dist[i] == Long.MAX_VALUE ? -1 : dist[i])).collect(Collectors.joining(" ")) + "\n" : "");
    }
}
