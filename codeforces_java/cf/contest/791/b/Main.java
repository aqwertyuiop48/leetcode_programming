import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 2] instanceof int[] o && new int[4] instanceof int[] st
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((st[1] = st[1] * 10 + x - 48) | (st[2] = 1)) < 0 : x == 45 ? (st[3] = 1) < 0 : st[2] == 1 && ((o[st[0]++] = st[3] == 1 ? -st[1] : st[1]) | (st[1] = 0) | (st[2] = 0) | (st[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && (Integer) o[1] instanceof Integer m && IntStream.rangeClosed(0, n).toArray() instanceof int[] par && new long[n + 1] instanceof long[] sz
                && new IntUnaryOperator[1] instanceof IntUnaryOperator[] F && (F[0] = x -> par[x] == x ? x : (par[x] = F[0].applyAsInt(par[x]))) != null
                && IntStream.range(0, m).allMatch(e -> (Integer) F[0].applyAsInt(o[2 + 2 * e]) instanceof Integer a && (Integer) F[0].applyAsInt(o[3 + 2 * e]) instanceof Integer b && (a - b == 0 || (par[a] = b) > 0))
                && IntStream.rangeClosed(1, n).allMatch(v -> ++sz[F[0].applyAsInt(v)] > 0)
                ? Arrays.stream(sz).map(s -> s * (s - 1) / 2).sum() == m ? "YES" : "NO" : "");
    }
}
