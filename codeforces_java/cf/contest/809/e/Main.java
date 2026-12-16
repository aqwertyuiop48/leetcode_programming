import java.math.BigInteger;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : ps[2] == 1 && ((o[ps[0]++] = ps[1]) | (ps[1] = 0) | (ps[2] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && (Long) 1000000007L instanceof Long M
                && new int[n + 2] instanceof int[] st
                && IntStream.range(0, n - 1).allMatch(i -> ++st[o[n + 1 + 2 * i] + 1] > 0 && ++st[o[n + 2 + 2 * i] + 1] > 0)
                && IntStream.rangeClosed(1, n).allMatch(v -> (st[v + 1] += st[v]) >= 0)
                && new int[n + 2] instanceof int[] pt && IntStream.rangeClosed(0, n + 1).allMatch(v -> (pt[v] = st[v]) >= 0)
                && new int[2 * n] instanceof int[] adj
                && IntStream.range(0, n - 1).allMatch(i -> (adj[pt[o[n + 1 + 2 * i]]++] = o[n + 2 + 2 * i]) > 0 && (adj[pt[o[n + 2 + 2 * i]]++] = o[n + 1 + 2 * i]) > 0)
                && new int[n + 1] instanceof int[] par && new int[n + 1] instanceof int[] dep && new int[n + 1] instanceof int[] tin && new int[n + 1] instanceof int[] stk && new int[4] instanceof int[] c
                && new int[n] instanceof int[] D && new int[n] instanceof int[] P && new int[n] instanceof int[] V
                && (stk[0] = 1) > 0 && (c[0] = 1) > 0
                && IntStream.range(0, n).allMatch(t -> (Integer) stk[--c[0]] instanceof Integer u && (tin[u] = t) >= 0 && (D[t] = dep[u]) >= 0 && (V[t] = o[u]) > 0 && (P[t] = tin[par[u]]) >= 0
                        && IntStream.range(st[u], st[u + 1]).allMatch(e -> adj[e] == par[u] || ((par[adj[e]] = u) > 0 && (dep[adj[e]] = dep[u] + 1) >= 0 && (stk[c[0]++] = adj[e]) > 0)))
                && (Integer) (32 - Integer.numberOfLeadingZeros(n)) instanceof Integer K
                && new int[K * n] instanceof int[] sp2
                && IntStream.range(0, n).allMatch(i -> (sp2[i] = P[i]) >= 0)
                && IntStream.range(1, K).allMatch(k -> IntStream.range(0, n - (1 << k) + 1).allMatch(i -> (sp2[k * n + i] = Math.min(sp2[(k - 1) * n + i], sp2[(k - 1) * n + i + (1 << (k - 1))])) >= 0))
                && ((IntBinaryOperator) ((x, y) -> x == y ? x : (Integer) (31 - Integer.numberOfLeadingZeros(y - x)) instanceof Integer k ? Math.min(sp2[k * n + x + 1], sp2[k * n + y - (1 << k) + 1]) : 0)) instanceof IntBinaryOperator lca
                && new int[n + 1] instanceof int[] phi && new int[n + 1] instanceof int[] mu
                && IntStream.rangeClosed(0, n).allMatch(i -> (phi[i] = i) >= 0)
                && IntStream.rangeClosed(2, n).allMatch(p -> phi[p] != p || IntStream.rangeClosed(1, n / p).allMatch(k -> (phi[k * p] -= phi[k * p] / p) >= 0))
                && (mu[1] = 1) > 0
                && IntStream.rangeClosed(1, n).allMatch(d -> IntStream.rangeClosed(2, n / d).allMatch(k -> (mu[k * d] -= mu[d]) * 0 == 0))
                && new long[n + 2] instanceof long[] inv && (inv[1] = 1) > 0
                && IntStream.rangeClosed(2, n).allMatch(i -> (inv[i] = (M - (M / i) * inv[(int) (M % i)] % M) % M) > 0)
                && new long[n + 1] instanceof long[] f && IntStream.rangeClosed(1, n).allMatch(g -> (f[g] = g * inv[phi[g]] % M) > 0)
                && new long[n + 1] instanceof long[] h
                && IntStream.rangeClosed(1, n).allMatch(g -> IntStream.rangeClosed(1, n / g).allMatch(k -> mu[k] == 0 || (h[g * k] = (h[g * k] + f[g] * mu[k] + M) % M) >= 0))
                && new int[n + 2] instanceof int[] dst
                && IntStream.rangeClosed(1, n).allMatch(d -> IntStream.rangeClosed(1, n / d).allMatch(k -> ++dst[d * k + 1] > 0))
                && IntStream.rangeClosed(1, n).allMatch(v -> (dst[v + 1] += dst[v]) >= 0)
                && new int[dst[n + 1] + 1] instanceof int[] dv && new int[n + 2] instanceof int[] dp && IntStream.rangeClosed(0, n + 1).allMatch(v -> (dp[v] = dst[v]) >= 0)
                && IntStream.rangeClosed(1, n).allMatch(d -> IntStream.rangeClosed(1, n / d).allMatch(k -> (dv[dp[d * k]++] = d) > 0))
                && new int[n + 2] instanceof int[] lo && IntStream.rangeClosed(1, n).allMatch(d -> (lo[d + 1] = lo[d] + n / d) > 0)
                && new int[n + 2] instanceof int[] fp && new int[dst[n + 1] + 1] instanceof int[] L
                && IntStream.range(0, n).allMatch(i -> IntStream.range(dst[V[i]], dst[V[i] + 1]).allMatch(e -> (L[lo[dv[e]] + fp[dv[e]]++] = i) >= 0))
                && new long[n] instanceof long[] Wt && new long[n] instanceof long[] Qt && new long[n] instanceof long[] wo && new long[8] instanceof long[] acc && new int[n + 5] instanceof int[] vs
                && ((IntBinaryOperator) ((t, p) -> (acc[0] = (acc[0] + D[t] * ((Wt[t] * Wt[t] - Qt[t] - wo[t] * wo[t] % M + 2 * M) % M)) % M) >= 0
                        && (p < 0 || ((Wt[p] = (Wt[p] + Wt[t]) % M) >= 0 && (Qt[p] = (Qt[p] + Wt[t] * Wt[t]) % M) >= 0)) ? 1 : 0)) instanceof IntBinaryOperator fin
                && IntStream.rangeClosed(1, n / 2).allMatch(d -> h[d] == 0 || (Integer) lo[d] instanceof Integer b && (Integer) (n / d) instanceof Integer cnt
                        && IntStream.range(0, cnt).allMatch(j -> (Integer) L[b + j] instanceof Integer x
                                && (c[1] == 0 || (Integer) lca.applyAsInt(vs[c[1] - 1], x) instanceof Integer l
                                        && (IntStream.range(0, n).anyMatch(z -> !(c[1] >= 2 && D[vs[c[1] - 2]] >= D[l] && fin.applyAsInt(vs[c[1] - 1], vs[c[1] - 2]) > 0 && --c[1] >= 0)) || true)
                                        && (vs[c[1] - 1] == l || (Wt[l] = 0) == 0 && (Qt[l] = 0) == 0 && (wo[l] = 0) == 0 && fin.applyAsInt(vs[c[1] - 1], l) > 0 && (vs[c[1] - 1] = l) >= 0))
                                && (vs[c[1]++] = x) >= 0 && (Wt[x] = wo[x] = phi[V[x]]) > 0 && (Qt[x] = 0) == 0
                                && (acc[1] = (acc[1] + wo[x]) % M) > 0 && (acc[2] = (acc[2] + wo[x] * D[x]) % M) >= 0 && (acc[3] = (acc[3] + wo[x] * wo[x] % M * D[x]) % M) >= 0)
                        && (IntStream.range(0, n).anyMatch(z -> !(c[1] >= 2 && fin.applyAsInt(vs[c[1] - 1], vs[c[1] - 2]) > 0 && --c[1] >= 0)) || true)
                        && fin.applyAsInt(vs[0], -1) > 0 && (c[1] = 0) == 0
                        && (acc[4] = (acc[4] + h[d] * 2 % M * (((acc[1] * acc[2] % M - acc[3] - acc[0]) % M + 2 * M) % M)) % M) >= 0
                        && (acc[0] = acc[1] = acc[2] = acc[3] = 0) == 0)
                && (Long) (acc[4] * BigInteger.valueOf(n * (n - 1L) % M).modInverse(BigInteger.valueOf(M)).longValue() % M) instanceof Long ans ? ans + "\n" : "");
    }
}
