
import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : x == 45 ? (ps[3] = 1) < 0 : ps[2] == 1 && ((o[ps[0]++] = ps[3] == 1 ? -ps[1] : ps[1]) | (ps[1] = 0) | (ps[2] = 0) | (ps[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && (Integer) o[1] instanceof Integer q && (Integer) (2 + n) instanceof Integer EB
                && new int[n + 2] instanceof int[] a && IntStream.rangeClosed(1, n).allMatch(i -> (a[i] = o[1 + i]) >= 0)
                && new int[n + 2] instanceof int[] st
                && IntStream.range(0, n - 1).allMatch(k -> ++st[o[EB + 2 * k] + 1] > 0 && ++st[o[EB + 2 * k + 1] + 1] > 0)
                && IntStream.rangeClosed(1, n).allMatch(v -> (st[v + 1] += st[v]) >= 0)
                && new int[n + 2] instanceof int[] pt && IntStream.rangeClosed(0, n + 1).allMatch(v -> (pt[v] = st[v]) >= 0)
                && new int[2 * n] instanceof int[] to
                && IntStream.range(0, n - 1).allMatch(k -> (to[pt[o[EB + 2 * k]]++] = o[EB + 2 * k + 1]) > 0 && (to[pt[o[EB + 2 * k + 1]]++] = o[EB + 2 * k]) > 0)
                && new int[n + 1] instanceof int[] qu && new int[n + 1] instanceof int[] par && new int[n + 1] instanceof int[] dep && new int[4] instanceof int[] h
                && (qu[0] = 1) > 0 && (h[0] = 1) > 0
                && new int[n + 1] instanceof int[] ord && new int[n + 1] instanceof int[] pn && new int[n + 1] instanceof int[] pa
                && IntStream.range(0, n).allMatch(t -> (Integer) qu[--h[0]] instanceof Integer u && (ord[t] = u) > 0
                        && IntStream.range(st[u], st[u + 1]).allMatch(e -> to[e] == par[u] || ((par[to[e]] = u) > 0 && (dep[to[e]] = dep[u] + 1) > 0 && (qu[h[0]++] = to[e]) > 0)))
                && new short[256] instanceof short[] T && new int[n + 1] instanceof int[] anc && (Integer) (IntStream.rangeClosed(1, n).map(v -> dep[v]).max().getAsInt() / 512 + 1) instanceof Integer H
                && new int[(n + 1) * 128] instanceof int[] g && new int[4] instanceof int[] lb && new int[2] instanceof int[] d
                && IntStream.range(0, n).map(t -> ord[t]).filter(u -> (pn[dep[u] + 1] = u) > 0 && (pa[dep[u]] = a[u]) >= 0 && dep[u] >= 511).allMatch(u -> (h[1] = dep[u]) > 0
                        && IntStream.range(128, 256).allMatch(i -> (T[i] = 0) == 0)
                        && IntStream.range(0, 512).allMatch(e -> (T[128 + (pa[h[1] - e] >> 9)] = (short) Math.max(T[128 + (pa[h[1] - e] >> 9)], ((pa[h[1] - e] & 511) ^ e) + 1)) > 0)
                        && (anc[u] = pn[h[1] - 511]) >= 0
                        && IntStream.rangeClosed(1, 127).map(i -> 128 - i).allMatch(i -> (T[i] = (short) ((T[2 * i] | T[2 * i + 1]) != 0 ? 1 : 0)) >= 0)
                        && IntStream.range(0, Math.min(H, ((H << 9) - dep[u]) / 512 + 1)).allMatch(k -> (Integer) 1 instanceof Integer d7 && (Integer) (2 * d7 + (((k >> 6) & 1) ^ ((T[2 * d7 + (((k >> 6) & 1) ^ 1)] + 65535) >>> 16))) instanceof Integer d6 && (Integer) (2 * d6 + (((k >> 5) & 1) ^ ((T[2 * d6 + (((k >> 5) & 1) ^ 1)] + 65535) >>> 16))) instanceof Integer d5 && (Integer) (2 * d5 + (((k >> 4) & 1) ^ ((T[2 * d5 + (((k >> 4) & 1) ^ 1)] + 65535) >>> 16))) instanceof Integer d4 && (Integer) (2 * d4 + (((k >> 3) & 1) ^ ((T[2 * d4 + (((k >> 3) & 1) ^ 1)] + 65535) >>> 16))) instanceof Integer d3 && (Integer) (2 * d3 + (((k >> 2) & 1) ^ ((T[2 * d3 + (((k >> 2) & 1) ^ 1)] + 65535) >>> 16))) instanceof Integer d2 && (Integer) (2 * d2 + (((k >> 1) & 1) ^ ((T[2 * d2 + (((k >> 1) & 1) ^ 1)] + 65535) >>> 16))) instanceof Integer d1 && (Integer) (2 * d1 + (((k >> 0) & 1) ^ ((T[2 * d1 + (((k >> 0) & 1) ^ 1)] + 65535) >>> 16))) instanceof Integer d0 && (g[(u << 7) + k] = (((d0 - 128) ^ k) << 9) | (T[d0] - 1)) >= 0))
                && new StringBuilder() instanceof StringBuilder sb && (Integer) (EB + 2 * (n - 1)) instanceof Integer QB
                && IntStream.range(0, q).allMatch(j -> (Integer) o[QB + 2 * j] instanceof Integer u && (Integer) o[QB + 2 * j + 1] instanceof Integer v
                        && (Integer) (dep[v] - dep[u] + 1) instanceof Integer len && (Integer) (len >> 9) instanceof Integer nf
                        && (lb[0] = 0) == 0 && (lb[1] = v) > 0
                        && IntStream.range(0, nf).allMatch(k -> (lb[0] = Math.max(lb[0], g[(lb[1] << 7) + k])) >= 0 && (lb[1] = anc[lb[1]]) >= 0)
                        && IntStream.range(nf << 9, len).allMatch(i -> (lb[0] = Math.max(lb[0], a[lb[1]] ^ i)) >= 0 && (lb[1] = par[lb[1]]) >= 0)
                        && sb.append(lb[0]).append('\n') != null)
                ? sb : "");
    }
}
