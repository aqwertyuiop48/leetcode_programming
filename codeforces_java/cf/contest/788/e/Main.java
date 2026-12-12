import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 2] instanceof int[] o && new int[4] instanceof int[] st
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((st[1] = st[1] * 10 + x - 48) | (st[2] = 1)) < 0 : x == 45 ? (st[3] = 1) < 0 : st[2] == 1 && ((o[st[0]++] = st[3] == 1 ? -st[1] : st[1]) | (st[1] = 0) | (st[2] = 0) | (st[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && (Integer) o[1 + n] instanceof Integer m
                && IntStream.range(0, n).map(i -> o[1 + i]).sorted().distinct().toArray() instanceof int[] vs
                && IntStream.range(0, n).map(i -> Arrays.binarySearch(vs, o[1 + i]) + 1).toArray() instanceof int[] rk
                && new int[vs.length + 2] instanceof int[] bit && new long[n] instanceof long[] L && new long[n] instanceof long[] R
                && IntStream.range(0, n).allMatch(i -> (L[i] = IntStream.iterate(rk[i], j -> j > 0, j -> j - (j & -j)).map(j -> bit[j]).sum()) >= 0
                        && IntStream.iterate(rk[i], j -> j <= vs.length, j -> j + (j & -j)).allMatch(j -> ++bit[j] > 0))
                && IntStream.of(0).peek(z -> Arrays.fill(bit, 0)).sum() == 0
                && IntStream.iterate(n - 1, i -> i >= 0, i -> i - 1).allMatch(i -> (R[i] = IntStream.iterate(rk[i], j -> j > 0, j -> j - (j & -j)).map(j -> bit[j]).sum()) >= 0
                        && IntStream.iterate(rk[i], j -> j <= vs.length, j -> j + (j & -j)).allMatch(j -> ++bit[j] > 0))
                && new int[vs.length + 1] instanceof int[] gcnt && IntStream.range(0, n).allMatch(i -> ++gcnt[rk[i]] > 0)
                && new int[vs.length + 2] instanceof int[] gbase && new int[vs.length + 2] instanceof int[] gsz
                && IntStream.rangeClosed(1, vs.length).allMatch(g -> (gsz[g] = Integer.highestOneBit(Math.max(1, 2 * gcnt[g] - 1))) > 0 && (gbase[g + 1] = gbase[g] + 2 * gsz[g]) > 0)
                && (Integer) gbase[vs.length + 1] instanceof Integer TOT
                && new long[TOT] instanceof long[] c && new long[TOT] instanceof long[] sl && new long[TOT] instanceof long[] sr
                && new long[TOT] instanceof long[] a2 && new long[TOT] instanceof long[] b2 && new long[TOT] instanceof long[] t3
                && new int[vs.length + 1] instanceof int[] fill && new int[n] instanceof int[] pidx
                && IntStream.range(0, n).allMatch(i -> (pidx[i] = fill[rk[i]]++) >= 0
                        && (c[gbase[rk[i]] + gsz[rk[i]] + pidx[i]] = 1) > 0 && (sl[gbase[rk[i]] + gsz[rk[i]] + pidx[i]] = L[i]) >= 0 && (sr[gbase[rk[i]] + gsz[rk[i]] + pidx[i]] = R[i]) >= 0)
                && new IntBinaryOperator[1] instanceof IntBinaryOperator[] MG
                && (MG[0] = (b, nd) -> (Integer) (b + nd) instanceof Integer x && (Integer) (b + 2 * nd) instanceof Integer y && (Integer) (b + 2 * nd + 1) instanceof Integer z
                        && (c[x] = c[y] + c[z]) >= 0 && (sl[x] = (sl[y] + sl[z]) % 1000000007) >= 0 && (sr[x] = (sr[y] + sr[z]) % 1000000007) >= 0
                        && (a2[x] = (a2[y] + a2[z] + sl[y] % 1000000007 * c[z]) % 1000000007) >= 0 && (b2[x] = (b2[y] + b2[z] + c[y] % 1000000007 * sr[z]) % 1000000007) >= 0
                        && (t3[x] = (t3[y] + t3[z] + a2[y] * sr[z] % 1000000007 + sl[y] * b2[z] % 1000000007) % 1000000007) >= 0 ? 0 : 0) != null
                && IntStream.rangeClosed(1, vs.length).allMatch(g -> IntStream.iterate(gsz[g] - 1, nd -> nd >= 1, nd -> nd - 1).allMatch(nd -> MG[0].applyAsInt(gbase[g], nd) == 0))
                && new long[]{0} instanceof long[] tot
                && IntStream.rangeClosed(1, vs.length).allMatch(g -> (tot[0] = (tot[0] + t3[gbase[g] + 1]) % 1000000007) >= 0)
                ? IntStream.range(0, m).mapToObj(qi -> (Integer) o[2 + n + 2 * qi] instanceof Integer tp && (Integer) (o[3 + n + 2 * qi] - 1) instanceof Integer x
                        && (Integer) rk[x] instanceof Integer g && (Integer) (gbase[g] + gsz[g] + pidx[x]) instanceof Integer leaf
                        && (tot[0] = (tot[0] - t3[gbase[g] + 1] + 1000000007) % 1000000007) >= 0
                        && (c[leaf] = tp == 2 ? 1 : 0) >= 0 && (sl[leaf] = tp == 2 ? L[x] : 0) >= 0 && (sr[leaf] = tp == 2 ? R[x] : 0) >= 0
                        && IntStream.iterate((gsz[g] + pidx[x]) / 2, nd -> nd >= 1, nd -> nd / 2).allMatch(nd -> MG[0].applyAsInt(gbase[g], nd) == 0)
                        && (tot[0] = (tot[0] + t3[gbase[g] + 1]) % 1000000007) >= 0
                        ? tot[0] + "\n" : "").collect(Collectors.joining()) : "");
    }
}
