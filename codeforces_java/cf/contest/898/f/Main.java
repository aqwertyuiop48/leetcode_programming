import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw
            && Integer.valueOf(IntStream.range(0, raw.length).filter(i -> raw[i] < '0').findFirst().orElse(raw.length)) instanceof Integer n
            && new long[n + 1] instanceof long[] h1
            && new long[n + 1] instanceof long[] h2
            && new long[n + 1] instanceof long[] p1
            && new long[n + 1] instanceof long[] p2
            && new int[]{0, 0} instanceof int[] res
            && new int[]{0} instanceof int[] cr
            && (p1[0] = 1) + (p2[0] = 1) == 2
            && IntStream.range(0, n).allMatch(i ->
                (h1[i + 1] = (h1[i] * 10 + raw[i] - '0') % 943464097L) >= 0
                & (h2[i + 1] = (h2[i] * 10 + raw[i] - '0') % 920246641L) >= 0
                & (p1[i + 1] = p1[i] * 10 % 943464097L) > 0
                & (p2[i + 1] = p2[i] * 10 % 920246641L) > 0)
            && ((IntBinaryOperator) (l, r) -> (int) (((h1[r] - h1[l] * p1[r - l]) % 943464097L + 943464097L) % 943464097L)) instanceof IntBinaryOperator v1
            && ((IntBinaryOperator) (l, r) -> (int) (((h2[r] - h2[l] * p2[r - l]) % 920246641L + 920246641L) % 920246641L)) instanceof IntBinaryOperator v2
            && ((IntBinaryOperator) (la, lc) ->
                Integer.valueOf(n - lc - la) instanceof Integer lb
                && la >= 1 && lb >= 1 && la <= lc && lb <= lc
                && (raw[0] != '0' || la == 1) && (raw[la] != '0' || lb == 1) && (raw[la + lb] != '0' || lc == 1)
                && ((long) v1.applyAsInt(0, la) + v1.applyAsInt(la, la + lb) - v1.applyAsInt(la + lb, n)) % 943464097L == 0
                && ((long) v2.applyAsInt(0, la) + v2.applyAsInt(la, la + lb) - v2.applyAsInt(la + lb, n)) % 920246641L == 0
                && (cr[0] = 0) == 0
                && IntStream.range(0, lc).allMatch(i ->
                    (cr[0] += (i < la ? raw[la - 1 - i] - '0' : 0) + (i < lb ? raw[la + lb - 1 - i] - '0' : 0)) % 10 == raw[n - 1 - i] - '0'
                    && (cr[0] /= 10) >= 0)
                && cr[0] == 0
                && (res[0] = la) > 0 && (res[1] = lb) > 0 ? 1 : 0) instanceof IntBinaryOperator ok
            && IntStream.rangeClosed(1, n - 2).anyMatch(lc ->
                ok.applyAsInt(lc, lc) > 0 || ok.applyAsInt(lc - 1, lc) > 0
                || ok.applyAsInt(n - 2 * lc, lc) > 0 || ok.applyAsInt(n - 2 * lc + 1, lc) > 0)
            ? new String(raw, 0, res[0]) + "+" + new String(raw, res[0], res[1]) + "=" + new String(raw, res[0] + res[1], n - res[0] - res[1])
            : "");
    }
}
