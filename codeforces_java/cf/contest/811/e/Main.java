import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0
                        : ps[2] == 1 && ((o[ps[0]++] = ps[1]) | (ps[1] = 0) | (ps[2] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && (Integer) o[1] instanceof Integer m && (Integer) o[2] instanceof Integer q
                && Arrays.copyOfRange(o, 3, 3 + n * m) instanceof int[] gg && (Integer) (3 + n * m) instanceof Integer Qb && (Integer) Math.max(1, m - 1) instanceof Integer W
                && (Integer) ((n - 1) * (m - 1)) instanceof Integer S
                && new int[m + 1] instanceof int[] vp && new int[m + 1] instanceof int[] hp
                && IntStream.range(0, m).allMatch(j -> (vp[j + 1] = vp[j] + (int) IntStream.range(0, n - 1).filter(i -> gg[i * m + j] == gg[(i + 1) * m + j]).count()) >= 0
                        && (hp[j + 1] = hp[j] + (j + 1 < m ? (int) IntStream.range(0, n).filter(i -> gg[i * m + j] == gg[i * m + j + 1]).count() : 0)) >= 0)
                && new int[m + 2] instanceof int[] up && new boolean[S + 1] instanceof boolean[] vis && new int[S + 2] instanceof int[] stk && new int[6] instanceof int[] st && new long[S + 1] instanceof long[] hk
                && ((IntPredicate) (u -> vis[u] || (vis[u] = true) && (stk[st[0]++] = u) >= 0)) instanceof IntPredicate pu
                && ((IntPredicate) (z0 -> IntStream.range(0, S + 2).anyMatch(zz -> st[0] == 0 || (Integer) stk[--st[0]] instanceof Integer v && (Integer) (v / W) instanceof Integer i && (Integer) (v % W) instanceof Integer j
                        && (st[5]++) >= 0 && (st[1] = Math.min(st[1], j)) >= 0 && (st[2] = Math.max(st[2], j)) >= 0
                        && (j >= W - 1 || gg[i * m + j + 1] == gg[(i + 1) * m + j + 1] || pu.test(v + 1)) && (j == 0 || gg[i * m + j] == gg[(i + 1) * m + j] || pu.test(v - 1))
                        && (i >= n - 2 || gg[(i + 1) * m + j] == gg[(i + 1) * m + j + 1] || pu.test(v + W)) && (i == 0 || gg[i * m + j] == gg[i * m + j + 1] || pu.test(v - W)) && false))) instanceof IntPredicate run
                && IntStream.range(0, S).allMatch(v -> (Integer) (v / W) instanceof Integer i && (Integer) (v % W) instanceof Integer j
                        && (!(i == 0 && gg[j] != gg[j + 1] || i == n - 2 && gg[(n - 1) * m + j] != gg[(n - 1) * m + j + 1] || j == 0 && gg[i * m] != gg[(i + 1) * m]
                                || j == W - 1 && gg[i * m + m - 1] != gg[(i + 1) * m + m - 1]) || pu.test(v)))
                && run.test(0) && (st[5] = 0) == 0
                && IntStream.range(0, S).allMatch(v0 -> vis[v0] || pu.test(v0) && (st[1] = 1 << 30) > 0 && (st[2] = -1) < 0 && (st[5] = 0) == 0 && run.test(0) && (st[5] == 1 ? ++up[st[1] + 1] > 0 : (hk[st[3]++] = ((long) st[1] << 20) | (st[2] + 1)) >= 0))
                && IntStream.range(0, m).allMatch(j -> (up[j + 1] += up[j]) >= 0) && Arrays.stream(hk, 0, st[3]).sorted().toArray() instanceof long[] hs
                && LongStream.range(0, q).map(i -> ((long) (o[Qb + 2 * (int) i] - 1) << 40) | ((long) (o[Qb + 2 * (int) i + 1] - 1) << 20) | i).sorted().toArray() instanceof long[] qk
                && new int[m + 2] instanceof int[] bit && new int[]{st[3] - 1, 0, 0} instanceof int[] bi && new int[q] instanceof int[] res
                && IntStream.range(0, q).map(t -> q - 1 - t).allMatch(t -> (Integer) (int) (qk[t] >> 40) instanceof Integer L && (Integer) (int) (qk[t] >> 20 & 0xFFFFF) instanceof Integer R
                        && (IntStream.range(0, 2 * S + 5).anyMatch(z -> !(bi[0] >= 0 && hs[bi[0]] >> 20 >= L && (bi[1] = (int) (hs[bi[0]] & 0xFFFFF) + 1) > 0
                                && (IntStream.range(0, 22).anyMatch(zz -> !(bi[1] <= m && bit[bi[1]]++ >= 0 && (bi[1] += bi[1] & -bi[1]) > 0)) || true) && bi[0]-- >= 0)) || true)
                        && (bi[1] = R + 1) > 0 && (bi[2] = 0) == 0 && (IntStream.range(0, 22).anyMatch(zz -> !(bi[1] > 0 && (bi[2] += bit[bi[1]]) >= 0 && (bi[1] -= bi[1] & -bi[1]) >= 0)) || true)
                        && (res[(int) (qk[t] & 0xFFFFF)] = n * (R - L + 1) - (vp[R + 1] - vp[L]) - (hp[R] - hp[L]) + bi[2] + up[R] - up[L]) > -1000000000)
                ? Arrays.stream(res).mapToObj(String::valueOf).collect(Collectors.joining("\n")) : "");
    }
}
