import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 2] instanceof int[] o && new int[4] instanceof int[] st
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((st[1] = st[1] * 10 + x - 48) | (st[2] = 1)) < 0 : x == 45 ? (st[3] = 1) < 0 : st[2] == 1 && ((o[st[0]++] = st[3] == 1 ? -st[1] : st[1]) | (st[1] = 0) | (st[2] = 0) | (st[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && (Integer) o[1] instanceof Integer q
                && (Integer) Math.max(1, (int) Math.sqrt(n) + 1) instanceof Integer Bp && (Integer) Math.max(1, (int) Math.sqrt(n / 2.0) + 1) instanceof Integer Bv
                && (Integer) ((n + Bv - 1) / Bv) instanceof Integer nbv && (Integer) ((n + Bp - 1) / Bp) instanceof Integer nbp
                && IntStream.range(0, n).toArray() instanceof int[] a && IntStream.range(0, n).toArray() instanceof int[] ps
                && new int[nbp * (nbv + 1)] instanceof int[] pre && new long[]{0} instanceof long[] inv && new int[]{0} instanceof int[] c
                && IntStream.range(0, nbp).allMatch(pb -> IntStream.rangeClosed(0, nbv).allMatch(j -> (pre[pb * (nbv + 1) + j] = Math.max(0, Math.min(j * Bv, Math.min(n, pb * Bp + Bp)) - pb * Bp)) >= 0))
                ? IntStream.range(0, q).mapToObj(qi -> (Integer) (Math.min(o[2 + 2 * qi], o[3 + 2 * qi]) - 1) instanceof Integer l && (Integer) (Math.max(o[2 + 2 * qi], o[3 + 2 * qi]) - 1) instanceof Integer r
                        && (l == r || (Integer) a[l] instanceof Integer x && (Integer) a[r] instanceof Integer y
                                && (Integer) Math.min(x, y) instanceof Integer lo && (Integer) Math.max(x, y) instanceof Integer hi && (c[0] = 0) == 0
                                && (Integer) (l + 1) instanceof Integer L && (Integer) (r - 1) instanceof Integer R
                                && (Integer) ((L + Bp - 1) / Bp) instanceof Integer pb1 && (Integer) ((R + 1) / Bp - 1) instanceof Integer pb2
                                && (pb1 > pb2
                                        ? (c[0] += (int) IntStream.rangeClosed(L, R).filter(k -> a[k] > lo && a[k] < hi).count()) >= 0
                                        : (c[0] += (int) IntStream.range(L, pb1 * Bp).filter(k -> a[k] > lo && a[k] < hi).count()) >= 0
                                                && (c[0] += (int) IntStream.rangeClosed((pb2 + 1) * Bp, R).filter(k -> a[k] > lo && a[k] < hi).count()) >= 0
                                                && (Integer) (pb1 * Bp) instanceof Integer FS && (Integer) ((pb2 + 1) * Bp - 1) instanceof Integer FE
                                                && (Integer) ((lo + Bv) / Bv) instanceof Integer vb1 && (Integer) (hi / Bv - 1) instanceof Integer vb2
                                                && (vb1 > vb2
                                                        ? (c[0] += (int) IntStream.range(lo + 1, hi).filter(v -> ps[v] >= FS && ps[v] <= FE).count()) >= 0
                                                        : (c[0] += IntStream.rangeClosed(pb1, pb2).map(pb -> pre[pb * (nbv + 1) + vb2 + 1] - pre[pb * (nbv + 1) + vb1]).sum()) >= 0
                                                                && (c[0] += (int) IntStream.range(lo + 1, vb1 * Bv).filter(v -> ps[v] >= FS && ps[v] <= FE).count()) >= 0
                                                                && (c[0] += (int) IntStream.range((vb2 + 1) * Bv, hi).filter(v -> ps[v] >= FS && ps[v] <= FE).count()) >= 0))
                                && (inv[0] += (x < y ? 1 : -1) * (2L * c[0] + 1)) >= 0
                                && (a[l] = y) >= 0 && (a[r] = x) >= 0 && (ps[y] = l) >= 0 && (ps[x] = r) >= 0
                                && IntStream.rangeClosed(lo / Bv + 1, hi / Bv).allMatch(j -> (pre[l / Bp * (nbv + 1) + j] += x < y ? -1 : 1) >= 0 && (pre[r / Bp * (nbv + 1) + j] += x < y ? 1 : -1) >= 0))
                        ? inv[0] + "\n" : "").collect(Collectors.joining()) : "");
    }
}
