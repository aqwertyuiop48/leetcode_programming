

import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(new StringTokenizer(new String(System.in.readAllBytes())) instanceof StringTokenizer st && st.nextToken() instanceof String s && st.nextToken() instanceof String t && (Integer) s.length() instanceof Integer n && (Integer) t.length() instanceof Integer m && (Integer) (n + 1) instanceof Integer NN && (Integer) Integer.parseInt(st.nextToken()) instanceof Integer qn
                && IntStream.concat(s.chars(), t.chars()).toArray() instanceof int[] u && new long[n + m + 1] instanceof long[] H && new long[n + m + 1] instanceof long[] pw && (Long) (System.nanoTime() % 1000000007L + 1000003L) instanceof Long base
                && new LongUnaryOperator[1] instanceof LongUnaryOperator[] fo && new LongBinaryOperator[1] instanceof LongBinaryOperator[] ml && new LongBinaryOperator[1] instanceof LongBinaryOperator[] hh && new LongBinaryOperator[1] instanceof LongBinaryOperator[] lc && new LongBinaryOperator[1] instanceof LongBinaryOperator[] sg
                && new IntBinaryOperator[1] instanceof IntBinaryOperator[] rb && new IntBinaryOperator[1] instanceof IntBinaryOperator[] cm && new IntBinaryOperator[1] instanceof IntBinaryOperator[] rm
                && new int[NN] instanceof int[] rank && new int[NN + 1] instanceof int[] order && new int[18 * NN] instanceof int[] sp && new int[18 * NN + 16] instanceof int[] stb && new int[]{-1} instanceof int[] cur && new int[2] instanceof int[] hs && new long[n + 2] instanceof long[] sumD && new long[n + 2] instanceof long[] sumA
                && new int[qn] instanceof int[] ql && new int[qn] instanceof int[] qr && new int[qn] instanceof int[] qk && new int[qn] instanceof int[] qx && new int[qn] instanceof int[] qy && new int[qn] instanceof int[] ans
                && (fo[0] = x -> (x & 2305843009213693951L) + (x >>> 61)) instanceof LongUnaryOperator
                && (ml[0] = (a, b) -> fo[0].applyAsLong((a * b & 2305843009213693951L) + ((a * b >>> 61) | (Math.multiplyHigh(a, b) << 3)))) instanceof LongBinaryOperator
                && (hh[0] = (l, len) -> fo[0].applyAsLong(H[(int) (l + len)] + 2305843009213693951L - ml[0].applyAsLong(H[(int) l], pw[(int) len]))) instanceof LongBinaryOperator
                && (pw[0] = 1) > 0
                && IntStream.range(0, n + m).filter(i -> (H[i + 1] = fo[0].applyAsLong(ml[0].applyAsLong(H[i], base) + u[i])) >= 0 && (pw[i + 1] = ml[0].applyAsLong(pw[i], base)) > 0).count() >= 0
                && (lc[0] = (pk, len) -> IntStream.iterate(31 - Integer.numberOfLeadingZeros((int) len), p -> p - 1).limit(32 - Integer.numberOfLeadingZeros((int) len)).reduce(0, (acc, p) -> acc + ((acc + (1 << p) <= len && (hh[0].applyAsLong((pk >> 20) + acc, 1 << p) - hh[0].applyAsLong((pk & 1048575) + acc, 1 << p)) % 2305843009213693951L == 0) ? (1 << p) : 0))) instanceof LongBinaryOperator
                && (sg[0] = (pk, len) -> len == 0 ? 0 : (Integer) IntStream.range(0, (int) Math.min(len, 12)).filter(z -> u[(int) (pk >> 20) + z] != u[(int) (pk & 1048575) + z]).findFirst().orElse(-1) instanceof Integer f0 && f0 >= 0 ? Integer.compare(u[(int) (pk >> 20) + f0], u[(int) (pk & 1048575) + f0]) : len <= 12 ? 0 : (hh[0].applyAsLong(pk >> 20, len) - hh[0].applyAsLong(pk & 1048575, len)) % 2305843009213693951L == 0 ? 0 : (Integer) (int) lc[0].applyAsLong(pk, len) instanceof Integer ell ? Integer.compare(u[(int) (pk >> 20) + ell], u[(int) (pk & 1048575) + ell]) : 0) instanceof LongBinaryOperator
                && (rb[0] = (a, b) -> (Integer) (b - a) instanceof Integer d ? ((Integer) (int) sg[0].applyAsLong((((long) n << 20) | a), Math.min(d, m)) instanceof Integer s1 && s1.intValue() != 0 ? s1.intValue() : (Integer) (int) sg[0].applyAsLong(d <= m ? (((long) (n + d) << 20) | n) : (((long) a << 20) | (a + m)), Math.abs(m - d)) instanceof Integer s2 && s2.intValue() != 0 ? s2.intValue() : (int) sg[0].applyAsLong(d <= m ? (((long) a << 20) | (n + m - d)) : (((long) (b - m) << 20) | n), d <= m ? d : m)) : 0) instanceof IntBinaryOperator
                && (cm[0] = (i, j) -> i == j ? 0 : (Integer) (i < j ? rb[0].applyAsInt(i, j) : -rb[0].applyAsInt(j, i)) instanceof Integer sgn && sgn.intValue() != 0 ? sgn.intValue() : Integer.compare(i, j)) instanceof IntBinaryOperator
                && IntStream.rangeClosed(0, n).boxed().parallel().sorted((p1, p2) -> cm[0].applyAsInt(p1, p2)).mapToInt(Integer::intValue).toArray() instanceof int[] ord
                && IntStream.range(0, NN).filter(i -> (rank[ord[i]] = i) >= 0 && (order[i] = ord[i]) >= 0 && (sp[i] = ord[i]) >= 0).count() >= 0
                && (order[NN] = -1) < 0
                && IntStream.range(0, NN).filter(i -> (sp[i] = rank[i]) >= 0).count() >= 0
                && IntStream.rangeClosed(1, 31 - Integer.numberOfLeadingZeros(NN)).filter(j -> IntStream.range(0, NN - (1 << j) + 1).filter(i -> (sp[j * NN + i] = Math.min(sp[(j - 1) * NN + i], sp[(j - 1) * NN + i + (1 << (j - 1))])) >= 0).count() >= 0).count() >= 0
                && (rm[0] = (lo, hi) -> Math.min(sp[(31 - Integer.numberOfLeadingZeros(hi - lo + 1)) * NN + lo], sp[(31 - Integer.numberOfLeadingZeros(hi - lo + 1)) * NN + hi - (1 << (31 - Integer.numberOfLeadingZeros(hi - lo + 1))) + 1])) instanceof IntBinaryOperator
                && IntStream.range(0, qn).filter(id -> (ql[id] = Integer.parseInt(st.nextToken())) >= 0 && (qr[id] = Integer.parseInt(st.nextToken())) >= 0 && (qk[id] = Integer.parseInt(st.nextToken())) > 0 && (qx[id] = Integer.parseInt(st.nextToken())) >= 0 && (qy[id] = Integer.parseInt(st.nextToken())) >= 0).count() >= 0
                && IntStream.range(0, qn).filter(id -> Integer.valueOf(ql[id]) instanceof Integer l && Integer.valueOf(qr[id]) instanceof Integer r && Integer.valueOf(qk[id]) instanceof Integer k && Integer.valueOf(qx[id]) instanceof Integer x && Integer.valueOf(Math.min(qy[id], k - 1)) instanceof Integer y && (qy[id] = y) >= -1
                    && (ans[id] = x > y ? -1 : (x == 0 && y == k - 1) ? order[rm[0].applyAsInt(l, r)] : -2) > -5
                    && (ans[id] != -2 || (sumD[k] += r / k - l / k + 1) > 0 && (sumA[k] += y - x + 1) > 0)).count() >= 0
                && IntStream.range(0, qn).parallel().filter(id -> ans[id] == -2 && Integer.valueOf(ql[id]) instanceof Integer l && Integer.valueOf(qr[id]) instanceof Integer r && Integer.valueOf(qk[id]) instanceof Integer k && Integer.valueOf(qx[id]) instanceof Integer x && Integer.valueOf(qy[id]) instanceof Integer y
                    && Integer.valueOf((31 - Integer.numberOfLeadingZeros(y - x + 1)) * NN + x) instanceof Integer og && Integer.valueOf(og + (y - x + 1) - (1 << (31 - Integer.numberOfLeadingZeros(y - x + 1)))) instanceof Integer og2
                    && (ans[id] = 3L * n * (31 - Integer.numberOfLeadingZeros(n / k + 1)) + 10 * sumA[k] < 10 * sumD[k] ? -3
                        : order[IntStream.concat(IntStream.of(l / k, r / k).map(tb -> Math.max(l, tb * k + x) > Math.min(r, tb * k + y) ? NN : rm[0].applyAsInt(Math.max(l, tb * k + x), Math.min(r, tb * k + y))), IntStream.range(l / k + 1, r / k).map(tb -> Math.min(sp[og + tb * k], sp[og2 + tb * k]))).min().orElse(NN)]) > -5).count() >= 0
                && IntStream.range(0, qn).filter(id -> ans[id] == -3).boxed().sorted(Comparator.comparingInt(id -> qk[id])).mapToInt(Integer::intValue).toArray() instanceof int[] ids
                && IntStream.of(ids).filter(id -> Integer.valueOf(qk[id]) instanceof Integer k && Integer.valueOf(ql[id]) instanceof Integer l && Integer.valueOf(qr[id]) instanceof Integer r && Integer.valueOf(qx[id]) instanceof Integer x && Integer.valueOf(qy[id]) instanceof Integer y
                    && (k.intValue() == cur[0] || (cur[0] = k) > 0 && Stream.of(0).peek(z -> System.arraycopy(rank, 0, stb, 0, NN)).findFirst().isPresent()
                        && IntStream.rangeClosed(1, 31 - Integer.numberOfLeadingZeros(n / k + 1)).filter(j -> Integer.valueOf(k << (j - 1)) instanceof Integer sh && Integer.valueOf((j - 1) * NN) instanceof Integer q0 && Integer.valueOf(j * NN) instanceof Integer o0
                            && IntStream.range(0, (NN - sh + 7) / 8).parallel().filter(c -> (stb[o0 + 8 * c] = Math.min(stb[q0 + 8 * c], stb[q0 + 8 * c + sh])) + (stb[o0 + 8 * c + 1] = Math.min(stb[q0 + 8 * c + 1], stb[q0 + 8 * c + 1 + sh])) + (stb[o0 + 8 * c + 2] = Math.min(stb[q0 + 8 * c + 2], stb[q0 + 8 * c + 2 + sh])) + (stb[o0 + 8 * c + 3] = Math.min(stb[q0 + 8 * c + 3], stb[q0 + 8 * c + 3 + sh]))
                                + (stb[o0 + 8 * c + 4] = Math.min(stb[q0 + 8 * c + 4], stb[q0 + 8 * c + 4 + sh])) + (stb[o0 + 8 * c + 5] = Math.min(stb[q0 + 8 * c + 5], stb[q0 + 8 * c + 5 + sh])) + (stb[o0 + 8 * c + 6] = Math.min(stb[q0 + 8 * c + 6], stb[q0 + 8 * c + 6 + sh])) + (stb[o0 + 8 * c + 7] = Math.min(stb[q0 + 8 * c + 7], stb[q0 + 8 * c + 7 + sh])) < 0).count() >= 0).count() >= 0)
                    && (ans[id] = order[IntStream.rangeClosed(x, y).map(c -> Integer.valueOf(l - c > 0 ? (l - c + k - 1) / k : 0) instanceof Integer lo && Integer.valueOf(r - c < 0 ? -1 : (r - c) / k) instanceof Integer hi && hi >= lo && Integer.valueOf(31 - Integer.numberOfLeadingZeros(hi - lo + 1)) instanceof Integer g
                        ? Math.min(stb[g * NN + lo * k + c], stb[g * NN + (hi - (1 << g) + 1) * k + c]) : NN).min().orElse(NN)]) > -5).count() >= 0
                ? IntStream.range(0, qn).mapToObj(id -> "" + ans[id]).collect(Collectors.joining(" ")) : "");
    }
}
