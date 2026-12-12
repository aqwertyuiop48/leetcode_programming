import java.util.*;
import java.util.function.*;
import java.util.stream.*;
import java.math.BigInteger;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(new String(System.in.readAllBytes()).trim().split("\\s+") instanceof String[] tk
                && tk[0].toCharArray() instanceof char[] C && tk[1].toCharArray() instanceof char[] E
                && (Integer) Integer.parseInt(tk[2]) instanceof Integer n
                && (Integer) C.length instanceof Integer Lc && (Integer) E.length instanceof Integer Ld
                && (Integer) (int) IntStream.range(0, Lc).filter(i -> C[i] == 'A').count() instanceof Integer AC
                && (Integer) (int) IntStream.range(0, Lc).filter(i -> C[i] == '?').count() instanceof Integer QC
                && (Integer) (int) IntStream.range(0, Ld).filter(i -> E[i] == 'A').count() instanceof Integer AD
                && (Integer) (int) IntStream.range(0, Ld).filter(i -> E[i] == '?').count() instanceof Integer QD
                && (Integer) (Lc - Ld) instanceof Integer DL
                && (Integer) Math.min(Lc, Ld) instanceof Integer L0
                && (Boolean) IntStream.range(0, L0).allMatch(i -> C[i] == '?' || E[i] == '?' || C[i] == E[i]) instanceof Boolean OK
                && (Integer) (int) IntStream.range(0, L0).filter(i -> C[i] == '?' && E[i] == '?').count() instanceof Integer BQ
                && (Integer) (Lc > Ld ? (int) IntStream.range(Ld, Lc).filter(i -> C[i] == 'A').count() : Lc < Ld ? (int) IntStream.range(Lc, Ld).filter(i -> E[i] == 'A').count() : 0) instanceof Integer AT
                && (Integer) (Lc > Ld ? (int) IntStream.range(Ld, Lc).filter(i -> C[i] == '?').count() : Lc < Ld ? (int) IntStream.range(Lc, Ld).filter(i -> E[i] == '?').count() : 0) instanceof Integer QT
                && (Integer) (QC + QD) instanceof Integer Q
                && (Integer) (Math.max(n, Math.max(Lc, Ld)) + 3) instanceof Integer MP
                && new long[MP] instanceof long[] p2 && (p2[0] = 1) == 1
                && IntStream.range(1, MP).allMatch(i -> (p2[i] = p2[i - 1] * 2 % 1000000007L) >= 0)
                && (Integer) (Q + QT + 3) instanceof Integer FN
                && new long[FN] instanceof long[] fc && new long[FN] instanceof long[] ifc
                && (fc[0] = 1) == 1 && IntStream.range(1, FN).allMatch(i -> (fc[i] = fc[i - 1] * i % 1000000007L) >= 0)
                && (ifc[FN - 1] = BigInteger.valueOf(fc[FN - 1]).modPow(BigInteger.valueOf(1000000005L), BigInteger.valueOf(1000000007L)).longValue()) >= 0
                && IntStream.range(0, FN - 1).map(i -> FN - 2 - i).allMatch(i -> (ifc[i] = ifc[i + 1] * (i + 1) % 1000000007L) >= 0)
                && new long[n + 2] instanceof long[] pr && new long[n + 2] instanceof long[] sb
                && IntStream.rangeClosed(1, n).allMatch(L -> (pr[L] = (p2[L] - sb[L] + 1000000007L) % 1000000007L) >= 0
                        && IntStream.rangeClosed(2, n / L).allMatch(t -> (sb[t * L] = (sb[t * L] + pr[L]) % 1000000007L) >= 0))
                && (Long) IntStream.rangeClosed(1, n).mapToLong(L -> pr[L] * (n / L) % 1000000007L * (n / L) % 1000000007L).reduce(0L, (x, y) -> (x + y) % 1000000007L) instanceof Long P0
                && new long[Q + 1] instanceof long[] cnt
                && IntStream.rangeClosed(0, Q).allMatch(k -> (cnt[k] = fc[Q] * ifc[k] % 1000000007L * ifc[Q - k] % 1000000007L) >= 0)
                && (Integer) (AC - AD - QD) instanceof Integer BASE
                && (!OK || (Lc == Ld
                        ? (cnt[-BASE] = (cnt[-BASE] - p2[BQ] + 1000000007L) % 1000000007L) >= 0
                        : IntStream.rangeClosed(0, QT).allMatch(jt -> (Integer) ((Lc > Ld ? AT + jt : -AT - jt) - BASE) instanceof Integer k
                                && (cnt[k] = (cnt[k] - p2[BQ] * (fc[QT] * ifc[jt] % 1000000007L * ifc[QT - jt] % 1000000007L) % 1000000007L + 1000000007L) % 1000000007L) >= 0)))
                && (Long) IntStream.rangeClosed(0, Q).mapToLong(k -> cnt[k] * ((Integer) (BASE + k) instanceof Integer al && (Integer) (DL - al) instanceof Integer be
                        ? al == 0 && be == 0 ? P0
                        : al == 0 || be == 0 || (al > 0) == (be > 0) ? 0L
                        : (Integer) BigInteger.valueOf(Math.abs(al)).gcd(BigInteger.valueOf(Math.abs(DL))).intValue() instanceof Integer g
                                && (Integer) Math.max(Math.abs(be) / g, Math.abs(al) / g) instanceof Integer MM
                                ? (p2[n / MM + 1] - 2 + 1000000007L) % 1000000007L : 0L
                        : 0L) % 1000000007L).reduce(0L, (x, y) -> (x + y) % 1000000007L) instanceof Long S1
                ? (S1 + (OK && Lc == Ld ? p2[BQ] * ((p2[n + 1] - 2 + 1000000007L) % 1000000007L) % 1000000007L * ((p2[n + 1] - 2 + 1000000007L) % 1000000007L) % 1000000007L : 0L)) % 1000000007L : 0);
    }
}
