import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 2] instanceof int[] o && new int[4] instanceof int[] st
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((st[1] = st[1] * 10 + x - 48) | (st[2] = 1)) < 0 : x == 45 ? (st[3] = 1) < 0 : st[2] == 1 && ((o[st[0]++] = st[3] == 1 ? -st[1] : st[1]) | (st[1] = 0) | (st[2] = 0) | (st[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && (Integer) o[1] instanceof Integer m && (Integer) o[2] instanceof Integer q && (Integer) (3 + 2 * m) instanceof Integer Q
                && new int[n + 2] instanceof int[] rs && new int[m + 1] instanceof int[] radj && new int[n + 2] instanceof int[] rp && new int[m + 1] instanceof int[] eu && new int[m + 1] instanceof int[] ew
                && IntStream.range(0, m).map(e -> (eu[e] = o[3 + 2 * e]) + (ew[e] = o[4 + 2 * e]) + (rs[o[4 + 2 * e] + 1]++)).sum() >= 0
                && IntStream.rangeClosed(1, n).map(i -> rs[i + 1] += rs[i]).sum() >= 0
                && IntStream.rangeClosed(1, n).map(v -> rp[v] = rs[v]).sum() >= 0
                && IntStream.range(0, m).map(e -> radj[rp[ew[e]]++] = eu[e]).sum() >= 0
                && new int[n + 2] instanceof int[] ps0 && new int[n + 2] instanceof int[] pre && new int[n + 2] instanceof int[] pcur && new int[q] instanceof int[] ord1 && new int[q] instanceof int[] ord
                && IntStream.range(0, q).mapToLong(j -> ps0[o[Q + 3 * j] + 1]++).sum() >= 0 && IntStream.rangeClosed(1, n).mapToLong(i -> ps0[i + 1] += ps0[i]).sum() >= 0
                && IntStream.range(0, q).mapToLong(j -> ord1[ps0[o[Q + 3 * j]]++] = j).sum() >= 0
                && IntStream.range(0, q).mapToLong(j -> pre[o[Q + 3 * j + 1] + 1]++).sum() >= 0 && IntStream.rangeClosed(1, n).mapToLong(i -> pre[i + 1] += pre[i]).sum() >= 0
                && IntStream.rangeClosed(1, n).mapToLong(i -> pcur[i] = pre[i]).sum() >= 0
                && IntStream.range(0, q).mapToLong(x -> ord[pcur[o[Q + 3 * ord1[x] + 1]]++] = ord1[x]).sum() >= 0
                && new int[q] instanceof int[] ans && IntStream.range(0, q).map(j -> ans[j] = -1).sum() <= 0
                && new int[n + 2] instanceof int[] qlo && new int[n + 2] instanceof int[] qhi && new int[n + 2] instanceof int[] vis && new int[n + 2] instanceof int[] queue
                && new int[n + 2] instanceof int[] head && new int[n + 2] instanceof int[] nsib && new int[n + 2] instanceof int[] nxt && new int[n + 2] instanceof int[] dep
                && new int[n + 2] instanceof int[] pth && new int[n + 2] instanceof int[] sk && new int[5] instanceof int[] bs && new int[1] instanceof int[] sp
                && ((IntUnaryOperator) c -> qhi[c] == 0 ? 0 : (int) IntStream.range(qlo[c], qhi[c]).filter(j -> (ans[ord[j]] = o[Q + 3 * ord[j] + 2] <= dep[c] + 1 ? pth[dep[c] - o[Q + 3 * ord[j] + 2] + 1] : -1) > -5).count()) instanceof IntUnaryOperator answer
                && IntStream.rangeClosed(1, n).filter(b -> (Integer) pre[b] instanceof Integer L && (Integer) pre[b + 1] instanceof Integer R && R > L
                    && IntStream.range(L, R).mapToLong(j -> (Integer) o[Q + 3 * ord[j]] instanceof Integer a ? (qhi[a] == 0 ? qlo[a] = j : 0) + (qhi[a] = j + 1) : 0).sum() >= 0
                    && (queue[0] = b) + (vis[b] = b) + (bs[0] = rs[b]) + (bs[1] = 0) + (bs[2] = 1) > 0 && (head[b] = -1) < 0 && (nxt[b] = 1 << 20) > 0
                    && (IntStream.range(0, n + m + 2).anyMatch(z -> !(bs[1] < bs[2] && ((bs[0] < rs[queue[bs[1]] + 1] ? (bs[3] = radj[bs[0]++]) >= 0 && (vis[bs[3]] == b ? queue[bs[1]] < nxt[bs[3]] ? (nxt[bs[3]] = queue[bs[1]]) > 0 : true
                        : (vis[bs[3]] = b) > 0 && (head[bs[3]] = -1) < 0 && (nxt[bs[3]] = queue[bs[1]]) > 0 && (queue[bs[2]++] = bs[3]) > 0)
                        : ++bs[1] < bs[2] ? (bs[0] = rs[queue[bs[1]]]) >= 0 : true) || true))) || true)
                    && IntStream.range(0, bs[2]).map(i -> queue[i] != b ? (nsib[queue[i]] = head[nxt[queue[i]]]) + (head[nxt[queue[i]]] = queue[i]) : 0).sum() >= Integer.MIN_VALUE
                    && (dep[b] = 0) + (pth[0] = b) + (sk[0] = b) + (sp[0] = 1) > 0 && answer.applyAsInt(b) > Integer.MIN_VALUE
                    && (IntStream.range(0, 2 * bs[2] + 1).anyMatch(z -> !(sp[0] > 0 && (((bs[3] = sk[sp[0] - 1]) >= 0 && (head[bs[3]] < 0 ? (sp[0]--) > 0
                        : (bs[4] = head[bs[3]]) >= 0 && (head[bs[3]] = nsib[bs[4]]) >= -1 && (dep[bs[4]] = dep[bs[3]] + 1) > 0 && (pth[dep[bs[4]]] = bs[4]) > 0 && (sk[sp[0]++] = bs[4]) > 0 && answer.applyAsInt(bs[4]) > Integer.MIN_VALUE)) || true))) || true)
                    && IntStream.range(L, R).map(j -> qhi[o[Q + 3 * ord[j]]] = 0).sum() >= 0).count() >= 0
                && new StringBuilder(q * 5) instanceof StringBuilder sb && IntStream.range(0, q).filter(j -> sb.append(ans[j]).append('\n') != null).count() >= 0 ? sb : "");
    }
}
