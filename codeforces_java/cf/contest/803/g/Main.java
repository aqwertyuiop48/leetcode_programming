import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : x == 45 ? (ps[3] = 1) < 0 : ps[2] == 1 && ((o[ps[0]++] = ps[3] == 1 ? -ps[1] : ps[1]) | (ps[1] = 0) | (ps[2] = 0) | (ps[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && (Integer) o[1] instanceof Integer k && (Integer) o[2 + n] instanceof Integer q
                && (Integer) (1 << 18) instanceof Integer SZ && (Integer) 18 instanceof Integer LOG && (Integer) Integer.MAX_VALUE instanceof Integer INF
                && new int[q] instanceof int[] qo && new int[]{3 + n} instanceof int[] pp
                && IntStream.range(0, q).allMatch(i -> (qo[i] = pp[0]) >= 0 && (pp[0] += o[pp[0]] == 1 ? 4 : 3) > 0)
                && new int[17 * n] instanceof int[] sp
                && IntStream.range(0, n).allMatch(i -> (sp[i] = o[2 + i]) >= 0)
                && IntStream.range(1, 17).allMatch(j -> IntStream.rangeClosed(0, n - (1 << j)).allMatch(i -> (sp[j * n + i] = Math.min(sp[(j - 1) * n + i], sp[(j - 1) * n + i + (1 << (j - 1))])) >= 0))
                && ((IntBinaryOperator) ((a, c) -> (Integer) (31 - Integer.numberOfLeadingZeros(c - a + 1)) instanceof Integer j ? Math.min(sp[j * n + a], sp[j * n + c - (1 << j) + 1]) : 0)) instanceof IntBinaryOperator rmq
                && (Integer) rmq.applyAsInt(0, n - 1) instanceof Integer gmin
                && IntStream.range(0, 2 * q).map(e -> (Integer) (e / 2) instanceof Integer i ? (e % 2 == 0 ? o[qo[i] + 1] - 1 : o[qo[i] + 2]) : 0).sorted().distinct().toArray() instanceof int[] pts
                && (Integer) pts.length instanceof Integer P
                && new int[2 * SZ] instanceof int[] d && new int[SZ] instanceof int[] lz
                && IntStream.range(0, 2 * SZ).allMatch(i -> (d[i] = INF) > 0)
                && IntStream.range(0, P - 1).allMatch(j -> (Integer) pts[j] instanceof Integer A && (Integer) (pts[j + 1] - 1) instanceof Integer C
                        && (d[SZ + j] = C - A + 1 >= n ? gmin : A % n <= C % n ? rmq.applyAsInt(A % n, C % n) : Math.min(rmq.applyAsInt(A % n, n - 1), rmq.applyAsInt(0, C % n))) >= 0)
                && IntStream.range(1, SZ).allMatch(t -> (Integer) (SZ - t) instanceof Integer i && (d[i] = Math.min(d[2 * i], d[2 * i + 1])) > 0)
                && ((IntBinaryOperator) ((x, v) -> (d[x] = v) >= 0 && (x >= SZ || (lz[x] = v + 1) > 0) ? 1 : 0)) instanceof IntBinaryOperator ap
                && ((IntPredicate) (x -> lz[x] == 0 || ap.applyAsInt(2 * x, lz[x] - 1) >= 0 && ap.applyAsInt(2 * x + 1, lz[x] - 1) >= 0 && (lz[x] = 0) == 0)) instanceof IntPredicate pu
                && new int[8] instanceof int[] u
                && ((IntPredicate) (zz -> IntStream.range(0, LOG).allMatch(t -> (Integer) (LOG - t) instanceof Integer i
                        && (((u[3] >> i) << i) == u[3] || pu.test(u[3] >> i)) && (((u[4] >> i) << i) == u[4] || pu.test((u[4] - 1) >> i))))) instanceof IntPredicate pushPh
                && ((IntPredicate) (zz -> IntStream.range(0, LOG).allMatch(t -> (Integer) (t + 1) instanceof Integer i
                        && (((u[3] >> i) << i) == u[3] || (d[u[3] >> i] = Math.min(d[2 * (u[3] >> i)], d[2 * (u[3] >> i) + 1])) > 0)
                        && (((u[4] >> i) << i) == u[4] || (d[(u[4] - 1) >> i] = Math.min(d[2 * ((u[4] - 1) >> i)], d[2 * ((u[4] - 1) >> i) + 1])) > 0)))) instanceof IntPredicate pullPh
                && new StringBuilder() instanceof StringBuilder sb
                && IntStream.range(0, q).allMatch(qi -> (Integer) qo[qi] instanceof Integer b
                        && (u[0] = Arrays.binarySearch(pts, o[b + 1] - 1) + SZ) > 0 && (u[1] = Arrays.binarySearch(pts, o[b + 2]) + SZ) > 0
                        && (u[3] = u[0]) > 0 && (u[4] = u[1]) > 0 && pushPh.test(0)
                        && (o[b] == 1
                                ? (u[2] = o[b + 3]) >= 0
                                        && IntStream.range(0, 20).allMatch(z -> u[0] >= u[1] || ((u[0] & 1) == 0 || ap.applyAsInt(u[0]++, u[2]) >= 0) && ((u[1] & 1) == 0 || ap.applyAsInt(--u[1], u[2]) >= 0) && (u[0] >>= 1) >= 0 && (u[1] >>= 1) >= 0)
                                        && pullPh.test(0)
                                : (u[5] = INF) > 0
                                        && IntStream.range(0, 20).allMatch(z -> u[0] >= u[1] || ((u[0] & 1) == 0 || (u[5] = Math.min(u[5], d[u[0]++])) > 0) && ((u[1] & 1) == 0 || (u[5] = Math.min(u[5], d[--u[1]])) > 0) && (u[0] >>= 1) >= 0 && (u[1] >>= 1) >= 0)
                                        && sb.append(u[5]).append('\n') != null))
                ? sb.toString() : "");
    }
}
