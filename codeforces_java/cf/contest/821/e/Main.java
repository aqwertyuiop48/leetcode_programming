import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(new StringTokenizer(new String(System.in.readAllBytes())) instanceof StringTokenizer tk && (Integer) Integer.parseInt(tk.nextToken()) instanceof Integer n && (Long) Long.parseLong(tk.nextToken()) instanceof Long k
                && new long[16] instanceof long[] v && new long[16] instanceof long[] w && new long[256] instanceof long[] M && new long[256] instanceof long[] T && (Long) 1000000007L instanceof Long P && (v[0] = 1) == 1
                && IntStream.range(0, n).allMatch(i -> (Long) Long.parseLong(tk.nextToken()) instanceof Long a && (Long) Long.parseLong(tk.nextToken()) instanceof Long b && (Integer) Integer.parseInt(tk.nextToken()) instanceof Integer c
                        && (Long) (Math.min(b, k) - a) instanceof Long e
                        && IntStream.range(0, 16).allMatch(y -> y <= c || (v[y] = 0) == 0)
                        && IntStream.range(0, 256).allMatch(ij -> (M[ij] = ij / 16 <= c && ij % 16 <= c && Math.abs(ij / 16 - ij % 16) <= 1 ? 1 : 0) >= 0)
                        && IntStream.range(0, 61).allMatch(j -> ((e >> j & 1) == 1 ? IntStream.range(0, 16).allMatch(y -> (w[y] = IntStream.range(0, 16).mapToLong(l -> v[l] * M[l * 16 + y] % P).sum() % P) >= 0) && IntStream.range(0, 16).allMatch(y -> (v[y] = w[y]) >= 0) : true)
                                && IntStream.range(0, 256).allMatch(ij -> (T[ij] = IntStream.range(0, 16).mapToLong(l -> M[ij / 16 * 16 + l] * M[l * 16 + ij % 16] % P).sum() % P) >= 0)
                                && IntStream.range(0, 256).allMatch(ij -> (M[ij] = T[ij]) >= 0)))
                ? v[0] : "");
    }
}
