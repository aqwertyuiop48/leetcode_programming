import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 2] instanceof int[] o && new int[4] instanceof int[] st
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((st[1] = st[1] * 10 + x - 48) | (st[2] = 1)) < 0 : x == 45 ? (st[3] = 1) < 0 : st[2] == 1 && ((o[st[0]++] = st[3] == 1 ? -st[1] : st[1]) | (st[1] = 0) | (st[2] = 0) | (st[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && (Integer) o[1] instanceof Integer m && new int[n + 1][2] instanceof int[][] sw && new int[n + 1] instanceof int[] sc && new int[]{2 + n} instanceof int[] p
                && IntStream.range(1, m + 1).allMatch(s -> IntStream.range(0, o[p[0]++]).allMatch(z -> (sw[o[p[0]]][sc[o[p[0]++]]++] = s) > 0))
                && IntStream.rangeClosed(0, m).toArray() instanceof int[] par && new int[m + 1] instanceof int[] px
                && new IntUnaryOperator[1] instanceof IntUnaryOperator[] F && (F[0] = x -> par[x] == x ? x : (Integer) F[0].applyAsInt(par[x]) instanceof Integer r ? (px[x] ^= px[par[x]]) * 0 + (par[x] = r) : 0) != null
                ? IntStream.rangeClosed(1, n).allMatch(d -> (Integer) sw[d][0] instanceof Integer a && (Integer) sw[d][1] instanceof Integer b && (Integer) (1 - o[1 + d]) instanceof Integer need
                        && (Integer) F[0].applyAsInt(a) instanceof Integer ra && (Integer) F[0].applyAsInt(b) instanceof Integer rb
                        && (ra - rb == 0 ? (px[a] ^ px[b]) == need : (par[ra] = rb) > 0 && (px[ra] = px[a] ^ px[b] ^ need) >= 0)) ? "YES" : "NO" : "");
    }
}
