import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : x == 45 ? (ps[3] = 1) < 0 : ps[2] == 1 && ((o[ps[0]++] = ps[3] == 1 ? -ps[1] : ps[1]) | (ps[1] = 0) | (ps[2] = 0) | (ps[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && (Integer) o[1] instanceof Integer m && (Integer) o[2 + 2 * m] instanceof Integer q
                && new int[4 * n] instanceof int[] lo && new int[4 * n] instanceof int[] hi
                && new int[4 * n] instanceof int[] mx && new int[4 * n] instanceof int[] se && new int[4 * n] instanceof int[] lz
                && new int[4] instanceof int[] qa
                && new IntPredicate[1] instanceof IntPredicate[] BU && new IntPredicate[1] instanceof IntPredicate[] UP && new IntUnaryOperator[1] instanceof IntUnaryOperator[] QY
                && (hi[1] = n - 1) >= 0
                && ((IntPredicate) (nd -> (mx[nd] = Math.max(mx[2 * nd], mx[2 * nd + 1])) > 0
                        && (se[nd] = mx[2 * nd] == mx[2 * nd + 1] ? Math.max(se[2 * nd], se[2 * nd + 1])
                                : Math.max(Math.min(mx[2 * nd], mx[2 * nd + 1]), mx[2 * nd] > mx[2 * nd + 1] ? se[2 * nd] : se[2 * nd + 1])) >= 0)) instanceof IntPredicate pl
                && ((IntPredicate) (nd -> lz[nd] == 0 || ((mx[2 * nd] <= se[nd] || (mx[2 * nd] = lz[nd]) > 0 && (lz[2 * nd] = lz[nd]) > 0)
                        && (mx[2 * nd + 1] <= se[nd] || (mx[2 * nd + 1] = lz[nd]) > 0 && (lz[2 * nd + 1] = lz[nd]) > 0)
                        && (lz[nd] = 0) == 0))) instanceof IntPredicate psh
                && (BU[0] = nd -> lo[nd] == hi[nd] ? (mx[nd] = lo[nd] + 1) > 0 && (se[nd] = 0) == 0
                        : (lo[2 * nd] = lo[nd]) >= 0 && (hi[2 * nd] = (lo[nd] + hi[nd]) / 2) >= 0 && (lo[2 * nd + 1] = (lo[nd] + hi[nd]) / 2 + 1) >= 0 && (hi[2 * nd + 1] = hi[nd]) >= 0
                                && BU[0].test(2 * nd) && BU[0].test(2 * nd + 1) && pl.test(nd)) != null
                && BU[0].test(1)
                && (UP[0] = nd -> lo[nd] > qa[0] - 1 || mx[nd] < qa[0]
                        || (hi[nd] <= qa[0] - 1 && se[nd] < qa[0]
                                ? (mx[nd] = qa[1]) > 0 && (lz[nd] = qa[1]) > 0
                                : psh.test(nd) && UP[0].test(2 * nd) && UP[0].test(2 * nd + 1) && pl.test(nd))) != null
                && (QY[0] = nd -> lo[nd] == hi[nd] ? mx[nd]
                        : psh.test(nd) && qa[2] - 1 <= hi[2 * nd] ? QY[0].applyAsInt(2 * nd) : QY[0].applyAsInt(2 * nd + 1)) != null
                && new int[n + 2] instanceof int[] rl && IntStream.range(0, m).allMatch(i -> (rl[o[3 + 2 * i]] = o[2 + 2 * i]) > 0)
                && new int[n + 2] instanceof int[] hd && new int[Math.max(1, q)] instanceof int[] nxt && new int[Math.max(1, q)] instanceof int[] ans
                && IntStream.of(0).peek(z -> Arrays.fill(hd, -1)).sum() == 0
                && IntStream.range(0, q).allMatch(j -> (nxt[j] = hd[o[4 + 2 * m + 2 * j]]) >= -1 && (hd[o[4 + 2 * m + 2 * j]] = j) >= 0)
                && IntStream.rangeClosed(1, n).allMatch(y -> (rl[y] == 0 || ((qa[0] = rl[y]) > 0 && (qa[1] = y) > 0 && UP[0].test(1)))
                        && IntStream.iterate(hd[y], jj -> jj >= 0, jj -> nxt[jj]).allMatch(jj -> (qa[2] = o[3 + 2 * m + 2 * jj]) > 0 && (ans[jj] = QY[0].applyAsInt(1)) > 0))
                ? IntStream.range(0, q).mapToObj(j -> String.valueOf(ans[j])).collect(Collectors.joining("\n")) + "\n" : "");
    }
}
