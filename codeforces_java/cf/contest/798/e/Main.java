import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : x == 45 ? (ps[3] = 1) < 0 : ps[2] == 1 && ((o[ps[0]++] = ps[3] == 1 ? -ps[1] : ps[1]) | (ps[1] = 0) | (ps[2] = 0) | (ps[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n
                && new int[n] instanceof int[] c && new int[n] instanceof int[] t
                && IntStream.range(0, n).allMatch(i -> (c[i] = o[1 + i] == -1 ? n : o[1 + i] - 1) >= 0 && (t[i] = n - 1) >= 0)
                && IntStream.range(0, n).allMatch(i -> c[i] >= n || (t[c[i]] = i) >= 0)
                && (Integer) Integer.highestOneBit(2 * n - 1) instanceof Integer SZ
                && new int[2 * SZ] instanceof int[] mx
                && IntStream.range(0, SZ).allMatch(i -> (mx[SZ + i] = i < n ? c[i] : -1) >= -1)
                && IntStream.range(1, SZ).allMatch(v -> (mx[SZ - v] = Math.max(mx[2 * (SZ - v)], mx[2 * (SZ - v) + 1])) >= -1)
                && new int[16] instanceof int[] nd
                && ((IntPredicate) (zz -> (mx[nd[9] = SZ + nd[7]] = -1) < 0
                        && IntStream.range(0, 21).allMatch(s -> (nd[9] >>= 1) == 0
                                || (mx[nd[9]] = Math.max(mx[2 * nd[9]], mx[2 * nd[9] + 1])) > -2))) instanceof IntPredicate del
                && ((IntPredicate) (zz -> (nd[0] = 1) > 0 && (nd[1] = 0) == 0 && (nd[2] = SZ - 1) >= 0
                        && IntStream.range(0, 21).allMatch(s -> nd[1] >= nd[2]
                                || (nd[8] = (nd[1] + nd[2]) >> 1) >= 0
                                        && (nd[4] <= nd[8] || mx[2 * nd[0]] > nd[5]
                                                ? (nd[0] = 2 * nd[0]) > 0 && (nd[2] = nd[8]) >= 0
                                                : (nd[0] = 2 * nd[0] + 1) > 0 && (nd[1] = nd[8] + 1) > 0))
                        && (nd[6] = nd[1] <= nd[4] && mx[nd[0]] > nd[5] ? nd[1] : -1) >= -1)) instanceof IntPredicate fnd
                && new int[n + 1] instanceof int[] st && new int[n] instanceof int[] vis && new int[n] instanceof int[] p && new int[2] instanceof int[] sp
                && IntStream.range(0, n).allMatch(s -> vis[s] == 1
                        || (vis[s] = 1) == 1 && (nd[7] = s) >= 0 && del.test(0) && (sp[0] = 0) == 0 && (st[sp[0]++] = s) >= 0
                        && (IntStream.range(0, 2 * n).anyMatch(z -> !(sp[0] > 0
                                && (nd[10] = st[sp[0] - 1]) >= 0
                                && (nd[4] = t[nd[10]]) >= 0 && (nd[5] = nd[10]) >= 0 && fnd.test(0)
                                && (nd[11] = nd[6] < 0 && c[nd[10]] < n && vis[c[nd[10]]] == 0 ? c[nd[10]] : nd[6]) >= -1
                                && (nd[11] < 0
                                        ? (p[nd[10]] = n - sp[1]++) > 0 && --sp[0] >= 0
                                        : (vis[nd[11]] = 1) == 1 && (nd[7] = nd[11]) >= 0 && del.test(0) && (st[sp[0]++] = nd[11]) >= 0))) || true))
                && new StringBuilder() instanceof StringBuilder sb
                && IntStream.range(0, n).allMatch(i -> sb.append(p[i]).append(i + 1 < n ? ' ' : '\n') != null)
                ? sb.toString() : "");
    }
}
