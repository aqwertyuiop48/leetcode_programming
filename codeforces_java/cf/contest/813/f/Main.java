import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : x == 45 ? (ps[3] = 1) < 0 : ps[2] == 1 && ((o[ps[0]++] = ps[3] == 1 ? -ps[1] : ps[1]) | (ps[1] = 0) | (ps[2] = 0) | (ps[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && (Integer) o[1] instanceof Integer q && (Integer) (n + 1) instanceof Integer N1
                && (Integer) (Integer.highestOneBit(Math.max(q, 2) - 1) << 1) instanceof Integer SZ
                && IntStream.range(0, q).mapToLong(t -> ((long) Math.min(o[2 + 2 * t], o[3 + 2 * t]) * N1 + Math.max(o[2 + 2 * t], o[3 + 2 * t]) << 17) | t).sorted().toArray() instanceof long[] ks
                && new int[q + 1] instanceof int[] ilo && new int[q + 1] instanceof int[] ihi && new int[q + 1] instanceof int[] iex && new int[q + 1] instanceof int[] iey && new int[6] instanceof int[] c
                && IntStream.range(0, q).allMatch(i -> (Integer) (int) (ks[i] & 131071) instanceof Integer t
                        && (c[0] = i > 0 && (ks[i - 1] >> 17) == (ks[i] >> 17) ? c[0] + 1 : 1) > 0
                        && ((c[0] & 1) == 1
                                ? (c[1] = t) >= 0 && (i + 1 < q && (ks[i + 1] >> 17) == (ks[i] >> 17) || (ilo[c[2]] = t) >= 0 && (ihi[c[2]] = q - 1) >= 0 && (iex[c[2]] = (int) ((ks[i] >> 17) / N1)) >= 0 && (iey[c[2]++] = (int) ((ks[i] >> 17) % N1)) > 0)
                                : (ilo[c[2]] = c[1]) >= 0 && (ihi[c[2]] = t - 1) >= 0 && (iex[c[2]] = (int) ((ks[i] >> 17) / N1)) >= 0 && (iey[c[2]++] = (int) ((ks[i] >> 17) % N1)) > 0))
                && (Integer) (c[2] * 36 + 10) instanceof Integer PM
                && new int[PM] instanceof int[] pn && new int[PM] instanceof int[] pe && new int[PM] instanceof int[] pe2 && new int[2 * SZ + 3] instanceof int[] st
                && ((IntPredicate) nd -> (pn[c[3]] = nd) > 0 && (pe[c[3]++] = c[4]) >= 0) instanceof IntPredicate addp
                && IntStream.range(0, c[2]).allMatch(j -> (c[4] = j) >= 0 && (c[5] = ilo[j] + SZ) > 0 && (st[0] = ihi[j] + SZ + 1) > 0
                        && (IntStream.range(0, 20).anyMatch(z -> !(c[5] < st[0] && ((c[5] & 1) == 0 || addp.test(c[5]++)) && ((st[0] & 1) == 0 || addp.test(--st[0])) && (c[5] >>= 1) >= 0 && (st[0] >>= 1) >= 0)) || true)
                        && (st[0] = 0) == 0)
                && IntStream.range(0, c[3]).allMatch(i -> ++st[pn[i] + 1] > 0)
                && IntStream.range(0, 2 * SZ + 2).allMatch(v -> (st[v + 1] += st[v]) >= 0)
                && new int[2 * SZ + 2] instanceof int[] pt && IntStream.range(0, 2 * SZ + 2).allMatch(v -> (pt[v] = st[v]) >= 0)
                && IntStream.range(0, c[3]).allMatch(i -> (pe2[pt[pn[i]]++] = pe[i]) >= 0)
                && new int[n + 1] instanceof int[] par && new int[n + 1] instanceof int[] sz && new int[n + 1] instanceof int[] pr && new int[q + 1] instanceof int[] rb
                && IntStream.rangeClosed(0, n).allMatch(v -> (par[v] = v) >= 0 && (sz[v] = 1) > 0)
                && new int[3] instanceof int[] f
                && ((IntUnaryOperator) x -> (f[2] = x) >= 0 && (f[1] = 0) == 0 && IntStream.range(0, 20).anyMatch(z -> par[f[2]] == f[2] || ((f[1] ^= pr[f[2]]) | (f[2] = par[f[2]])) < 0) ? f[2] : 0) instanceof IntUnaryOperator find
                && new int[8] instanceof int[] u && new int[1] instanceof int[] rs
                && ((IntPredicate) e -> find.applyAsInt(iex[e]) >= 0 && (u[0] = f[2]) > 0 && (u[1] = f[1]) >= 0 && find.applyAsInt(iey[e]) >= 0 && (u[2] = f[2]) > 0 && (u[3] = f[1]) >= 0
                        && (u[0] == u[2] ? u[1] != u[3]
                                : (u[4] = sz[u[0]] < sz[u[2]] ? u[0] : u[2]) > 0 && (u[5] = u[0] ^ u[2] ^ u[4]) > 0 && (par[u[4]] = u[5]) > 0 && (pr[u[4]] = u[1] ^ u[3] ^ 1) >= 0 && (sz[u[5]] += sz[u[4]]) > 0 && (rb[rs[0]++] = u[4]) > 0)) instanceof IntPredicate uni
                && new byte[q + 1] instanceof byte[] ans && IntStream.range(0, q).allMatch(t -> (ans[t] = 1) > 0)
                && (Integer) (4 * SZ + 10) instanceof Integer SS
                && new int[SS] instanceof int[] stk && new int[2 * SZ + 2] instanceof int[] sv && new int[3] instanceof int[] sp && (stk[0] = 1) > 0 && (sp[0] = 1) > 0
                && (IntStream.range(0, SS).anyMatch(z -> !(sp[0] > 0 && (Integer) stk[--sp[0]] instanceof Integer t
                        && (t < 0
                                ? (IntStream.range(0, q + 2).anyMatch(zz -> rs[0] <= sv[-t] || (par[rb[--rs[0]]] >= 0 && (sz[par[rb[rs[0]]]] -= sz[rb[rs[0]]]) > 0 && (par[rb[rs[0]]] = rb[rs[0]]) >= 0 && (pr[rb[rs[0]]] = 0) == 0 && false)) || true)
                                : (Integer) (31 - Integer.numberOfLeadingZeros(t)) instanceof Integer d && (Integer) (SZ >> d) instanceof Integer w && (Integer) ((t - (1 << d)) * w) instanceof Integer lo
                                        && (lo >= q || (sv[t] = rs[0]) >= 0 && (stk[sp[0]++] = -t) < 0
                                                && (IntStream.range(st[t], st[t + 1]).allMatch(i -> uni.test(pe2[i]))
                                                        ? t >= SZ || (stk[sp[0]++] = 2 * t) > 0 && (stk[sp[0]++] = 2 * t + 1) > 0
                                                        : IntStream.range(lo, Math.min(lo + w, q)).allMatch(tt -> (ans[tt] = 0) == 0)))))) || true)
                ? IntStream.range(0, q).mapToObj(t -> ans[t] == 1 ? "YES" : "NO").collect(Collectors.joining("\n")) : "");
    }
}
