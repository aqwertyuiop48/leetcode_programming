
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 2] instanceof int[] o && new int[4] instanceof int[] st
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((st[1] = st[1] * 10 + x - 48) | (st[2] = 1)) < 0 : x == 45 ? (st[3] = 1) < 0 : st[2] == 1 && ((o[st[0]++] = st[3] == 1 ? -st[1] : st[1]) | (st[1] = 0) | (st[2] = 0) | (st[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && (Integer) o[1 + n] instanceof Integer q && Arrays.copyOfRange(o, 1, 1 + n) instanceof int[] a
                && Arrays.stream(a).distinct().sorted().toArray() instanceof int[] vals && (Integer) vals.length instanceof Integer V
                && (Integer) Integer.highestOneBit(Math.max(V, 2) * 2 - 1) instanceof Integer S
                && new int[2 * S] instanceof int[] mp && IntStream.of(0).peek(z -> Arrays.fill(mp, -1)).sum() == 0
                && new int[n + 2] instanceof int[] bit && IntStream.of(0).peek(z -> Arrays.fill(bit, Integer.MAX_VALUE)).sum() == 0
                && new int[n] instanceof int[] id && IntStream.range(0, n).allMatch(i -> (id[i] = Arrays.binarySearch(vals, a[i])) >= 0)
                && ((IntUnaryOperator) (v -> Arrays.binarySearch(vals, v))).andThen(r -> r ^ (r >> 31)) instanceof IntUnaryOperator lb
                && new int[q] instanceof int[] ql && new int[q] instanceof int[] nxt && new int[n] instanceof int[] head && IntStream.of(0).peek(z -> Arrays.fill(head, -1)).sum() == 0
                && IntStream.range(0, q).allMatch(i -> (ql[i] = o[2 + n + 2 * i] - 1) >= 0 && (nxt[i] = head[o[3 + n + 2 * i] - 1]) > -2 && (head[o[3 + n + 2 * i] - 1] = i) >= 0)
                && new int[q] instanceof int[] ans && new int[14] instanceof int[] s
                && (IntBinaryOperator) ((k, v) -> (s[k] = v) & 0) instanceof IntBinaryOperator w
                && (IntPredicate) (z -> s[1] == 1 ? (s[2] < s[3]
                        ? ((s[2] & 1) == 1 ? (s[4] = Math.max(s[4], mp[s[2]++])) : 0) + ((s[3] & 1) == 1 ? (s[4] = Math.max(s[4], mp[--s[3]])) : 0) > Integer.MAX_VALUE || ((s[2] >>= 1) + (s[3] >>= 1)) < 0
                        : s[4] < 0
                            ? (s[5] == 0 ? (w.applyAsInt(5, 1) | w.applyAsInt(2, S) | w.applyAsInt(3, id[s[0]] + S + 1) | w.applyAsInt(4, -1)) > 0 : (w.applyAsInt(1, 3) | w.applyAsInt(8, id[s[0]] + S)) > 0)
                            : (w.applyAsInt(6, n - s[4]) | w.applyAsInt(9, Math.abs(a[s[4]] - a[s[0]])) | w.applyAsInt(1, 2)
                                | (s[5] == 0
                                    ? w.applyAsInt(2, id[s[0]] + S) | w.applyAsInt(3, (s[9] == 0 ? id[s[0]] : lb.applyAsInt((int) (((long) a[s[0]] + a[s[4]]) / 2 + 1))) + S) | w.applyAsInt(4, -1)
                                    : w.applyAsInt(3, id[s[0]] + S + 1) | w.applyAsInt(2, (s[9] == 0 ? id[s[0]] + 1 : lb.applyAsInt((int) (((long) a[s[0]] + a[s[4]] + 1) / 2))) + S) | w.applyAsInt(4, -1))) > 0)
                    : s[1] == 2 ? (s[6] > n || bit[s[6]] <= s[9] ? w.applyAsInt(1, 1) > 0 : (((bit[s[6]] = s[9]) & 0) | w.applyAsInt(6, s[6] + (s[6] & -s[6]))) > 0)
                    : s[1] == 3 ? (s[8] > 0 ? (((mp[s[8]] = Math.max(mp[s[8]], s[0])) & 0) | w.applyAsInt(8, s[8] >> 1)) > 0 : (w.applyAsInt(1, 4) | w.applyAsInt(7, head[s[0]])) > 0)
                    : s[1] == 4 ? (s[7] >= 0 ? (w.applyAsInt(10, n - ql[s[7]]) | w.applyAsInt(11, Integer.MAX_VALUE) | w.applyAsInt(1, 5)) > 0 : (w.applyAsInt(0, s[0] + 1) | w.applyAsInt(1, 0)) > 0)
                    : s[1] == 5 ? (s[10] > 0 ? (w.applyAsInt(11, Math.min(s[11], bit[s[10]])) | w.applyAsInt(10, s[10] - (s[10] & -s[10]))) > 0 : (((ans[s[7]] = s[11]) & 0) | w.applyAsInt(7, nxt[s[7]]) | w.applyAsInt(1, 4)) > 0)
                    : s[0] >= n || (w.applyAsInt(2, id[s[0]] + S) | w.applyAsInt(3, V + S) | w.applyAsInt(4, -1) | w.applyAsInt(5, 0) | w.applyAsInt(1, 1)) > 0) instanceof IntPredicate step
                && LongStream.range(0, Long.MAX_VALUE).anyMatch(z -> step.test(0))
                && new StringBuilder() instanceof StringBuilder sb && IntStream.range(0, q).allMatch(i -> sb.append(ans[i]).append('\n') != null)
                ? sb.toString() : "");
    }
}
