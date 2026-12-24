import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 2] instanceof int[] o && new int[4] instanceof int[] st
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((st[1] = st[1] * 10 + x - 48) | (st[2] = 1)) < 0 : x == 45 ? (st[3] = 1) < 0 : st[2] == 1 && ((o[st[0]++] = st[3] == 1 ? -st[1] : st[1]) | (st[1] = 0) | (st[2] = 0) | (st[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && (Integer) o[1] instanceof Integer m && (Integer) o[2] instanceof Integer k
                && (Integer) (IntStream.range(0, m).map(i -> o[3 + 4 * i]).max().getAsInt() + 2) instanceof Integer D
                && IntStream.range(0, m).mapToLong(i -> ((long) o[3 + 4 * i] << 20) | i).sorted().toArray() instanceof long[] S
                && IntStream.range(0, m).map(j -> (int) (S[j] >> 20)).toArray() instanceof int[] dy
                && IntStream.range(0, m).map(j -> o[4 + 4 * (int) (S[j] & 1048575)]).toArray() instanceof int[] F
                && IntStream.range(0, m).map(j -> o[5 + 4 * (int) (S[j] & 1048575)]).toArray() instanceof int[] T
                && IntStream.range(0, m).map(j -> o[6 + 4 * (int) (S[j] & 1048575)]).toArray() instanceof int[] C
                && new long[D + 2] instanceof long[] pre && new long[D + 2] instanceof long[] suf && new long[n + 1] instanceof long[] best && new long[2] instanceof long[] cs
                && ((IntBinaryOperator) (f, c) -> best[f] == 0 ? (int) ((cs[0] += 1) + (cs[1] += c) + (best[f] = c)) * 0 : c < best[f] ? (int) ((cs[1] += c - best[f]) + (best[f] = c)) * 0 : 0) instanceof IntBinaryOperator upd
                && IntStream.range(0, m).allMatch(j -> (T[j] == 0 && F[j] > 0 ? upd.applyAsInt(F[j], C[j]) : 0) == 0
                        && IntStream.range(dy[j], j + 1 < m ? dy[j + 1] : D + 1).filter(x -> (pre[x] = cs[0] == n ? cs[1] : 0) < 0).count() == 0)
                && IntStream.range(0, n + 1).filter(c -> (best[c] = 0) < 0).count() == 0 && (cs[0] = 0) + (cs[1] = 0) == 0
                && IntStream.range(0, m).allMatch(jj -> (Integer) (m - 1 - jj) instanceof Integer j && (F[j] == 0 && T[j] > 0 ? upd.applyAsInt(T[j], C[j]) : 0) == 0
                        && IntStream.rangeClosed(j > 0 ? dy[j - 1] + 1 : 1, dy[j]).filter(x -> (suf[x] = cs[0] == n ? cs[1] : 0) < 0).count() == 0)
                && IntStream.rangeClosed(1, D - k - 1).filter(d -> pre[d] > 0 && suf[d + k + 1] > 0).mapToLong(d -> pre[d] + suf[d + k + 1]).min() instanceof OptionalLong r
                ? (r.isPresent() ? r.getAsLong() : -1) : "");
    }
}
