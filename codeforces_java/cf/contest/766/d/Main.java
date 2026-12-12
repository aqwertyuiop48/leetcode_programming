import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(new String(System.in.readAllBytes()).trim().split("\\s+") instanceof String[] t && (Integer) Integer.parseInt(t[0]) instanceof Integer n && (Integer) Integer.parseInt(t[1]) instanceof Integer m && (Integer) Integer.parseInt(t[2]) instanceof Integer q
                && new HashMap<String, Integer>() instanceof HashMap<String, Integer> id && IntStream.range(0, n).allMatch(i -> id.put(t[3 + i], i) == null || true)
                && new int[n] instanceof int[] par && new int[n] instanceof int[] px && new int[n] instanceof int[] sz && IntStream.range(0, n).allMatch(i -> (par[i] = i) + (sz[i] = 1) > 0)
                && new IntUnaryOperator[1] instanceof IntUnaryOperator[] F && (F[0] = x -> par[x] == x ? x : (Integer) F[0].applyAsInt(par[x]) instanceof Integer r ? (px[x] ^= px[par[x]]) * 0 + (par[x] = r) : 0) != null
                ? IntStream.range(0, m + q).mapToObj(i -> i < m ? (Integer) (Integer.parseInt(t[3 + n + 3 * i]) - 1) instanceof Integer rel && (Integer) id.get(t[4 + n + 3 * i]) instanceof Integer x && (Integer) id.get(t[5 + n + 3 * i]) instanceof Integer y
                            && (Integer) F[0].applyAsInt(x) instanceof Integer rx && (Integer) F[0].applyAsInt(y) instanceof Integer ry
                            ? rx - ry == 0 ? ((px[x] ^ px[y]) == rel ? "YES" : "NO") : (sz[rx] < sz[ry] ? (par[rx] = ry) + (px[rx] = px[x] ^ px[y] ^ rel) + (sz[ry] += sz[rx]) : (par[ry] = rx) + (px[ry] = px[x] ^ px[y] ^ rel) + (sz[rx] += sz[ry])) >= 0 ? "YES" : "" : ""
                        : (Integer) id.get(t[3 + n + 3 * m + 2 * (i - m)]) instanceof Integer x && (Integer) id.get(t[4 + n + 3 * m + 2 * (i - m)]) instanceof Integer y && (Integer) F[0].applyAsInt(x) instanceof Integer rx && (Integer) F[0].applyAsInt(y) instanceof Integer ry
                            ? rx - ry != 0 ? "3" : (px[x] ^ px[y]) == 0 ? "1" : "2" : "").collect(Collectors.joining("\n")) : "");
    }
}
