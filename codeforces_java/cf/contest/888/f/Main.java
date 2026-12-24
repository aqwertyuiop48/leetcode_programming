import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : x == 45 ? (ps[3] = 1) < 0 : ps[2] == 1 && ((o[ps[0]++] = ps[3] == 1 ? -ps[1] : ps[1]) | (ps[1] = 0) | (ps[2] = 0) | (ps[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n
                && new long[n][n] instanceof long[][] T && new long[n][n] instanceof long[][] TT && new long[n][n] instanceof long[][] E
                && IntStream.range(0, n).mapToLong(i -> (T[i][i] = 1) + (TT[i][i] = 1)).sum() >= 0
                && IntStream.range(1, n).mapToLong(len -> IntStream.range(0, n - len).mapToLong(l -> (T[l] instanceof long[] tl && TT[l + len] instanceof long[] tr && E[l] instanceof long[] el)
                        ? (el[l + len] = o[1 + l * n + l + len] == 1 ? IntStream.range(l, l + len).mapToLong(m -> tl[m] * tr[m + 1] % 1000000007L).sum() % 1000000007L : 0) * 0
                        + (tr[l] = (tl[l + len] = IntStream.rangeClosed(l + 1, l + len).mapToLong(k -> el[k] * tr[k] % 1000000007L).sum() % 1000000007L)) : 0L).sum()).sum() >= 0
                ? (Object) T[0][n - 1] : "");
    }
}
