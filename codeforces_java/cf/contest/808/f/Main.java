import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0
                        : ps[2] == 1 && ((o[ps[0]++] = ps[1]) | (ps[1] = 0) | (ps[2] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && (Integer) o[1] instanceof Integer k && (Integer) (n + 2) instanceof Integer V
                && new int[V * V] instanceof int[] cap && new int[V] instanceof int[] level && new int[V] instanceof int[] it && new int[V] instanceof int[] q && new int[V + 1] instanceof int[] stk
                && new int[8] instanceof int[] st && new int[n] instanceof int[] w && new boolean[200001] instanceof boolean[] comp
                && IntStream.rangeClosed(2, 447).allMatch(i -> comp[i] || IntStream.rangeClosed(0, (200000 - i * i) / i).allMatch(j -> (comp[i * i + j * i] = true)))
                ? IntStream.rangeClosed(1, n).filter(L -> (Integer) IntStream.range(0, n).filter(i -> o[3 + 3 * i] == 1 && o[4 + 3 * i] <= L).map(i -> o[2 + 3 * i]).max().orElse(0) instanceof Integer mx
                        && (Integer) IntStream.range(0, n).filter(i -> o[3 + 3 * i] == 1 && o[4 + 3 * i] <= L && o[2 + 3 * i] == mx).findFirst().orElse(-1) instanceof Integer f1
                        && IntStream.range(0, n).allMatch(i -> (w[i] = o[4 + 3 * i] <= L && (o[3 + 3 * i] != 1 || i == f1) ? o[2 + 3 * i] : 0) >= 0)
                        && IntStream.of(w).sum() >= k
                        && IntStream.range(0, V * V).allMatch(i -> (cap[i] = 0) == 0)
                        && IntStream.range(0, n).allMatch(i -> w[i] == 0 || (o[3 + 3 * i] % 2 == 1 ? (cap[i + 2] = w[i]) > 0 : (cap[(i + 2) * V + 1] = w[i]) > 0))
                        && IntStream.range(0, n * n).allMatch(x -> w[x / n] == 0 || w[x % n] == 0 || o[3 + 3 * (x / n)] % 2 == 0 || o[3 + 3 * (x % n)] % 2 == 1
                                || comp[o[3 + 3 * (x / n)] + o[3 + 3 * (x % n)]] || (cap[(x / n + 2) * V + x % n + 2] = 1000000000) > 0)
                        && (st[0] = 0) == 0
                        && IntStream.range(0, V + 2).anyMatch(ph -> !(IntStream.range(0, V).allMatch(i -> (level[i] = -1) < 0) && (level[0] = 0) == 0 && (q[0] = 0) == 0 && (st[5] = 0) == 0 && (st[6] = 1) > 0
                                && (IntStream.range(0, V + 1).allMatch(z -> st[5] >= st[6] ? false : (st[7] = q[st[5]++]) >= 0
                                        && IntStream.range(0, V).allMatch(u -> cap[st[7] * V + u] <= 0 || level[u] >= 0 || (level[u] = level[st[7]] + 1) > 0 && (q[st[6]++] = u) >= 0)) || true)
                                && (level[1] < 0 || IntStream.range(0, V).allMatch(i -> (it[i] = 0) == 0) && (stk[0] = 0) == 0 && (st[1] = 1) > 0
                                        && (IntStream.range(0, Integer.MAX_VALUE).anyMatch(z -> st[1] == 0 || (st[2] = stk[st[1] - 1]) >= 0
                                                && (st[2] == 1
                                                        ? (st[4] = IntStream.range(0, st[1] - 1).map(i -> cap[stk[i] * V + stk[i + 1]]).min().getAsInt()) > 0
                                                                && IntStream.range(0, st[1] - 1).allMatch(i -> (cap[stk[i] * V + stk[i + 1]] -= st[4]) >= 0 && (cap[stk[i + 1] * V + stk[i]] += st[4]) > 0)
                                                                && (st[0] += st[4]) > 0 && (st[1] = 1) > 0
                                                        : (st[3] = IntStream.range(it[st[2]], V).filter(u -> cap[st[2] * V + u] > 0 && level[u] == level[st[2]] + 1).findFirst().orElse(-1)) >= 0
                                                                ? (it[st[2]] = st[3]) >= 0 && (stk[st[1]++] = st[3]) >= 0
                                                                : (level[st[2]] = -1) < 0 && --st[1] >= 0)
                                                && false) && false))
                                ? false : true))
                        && IntStream.of(w).sum() - st[0] >= k).findFirst().orElse(-1) : "");
    }
}
