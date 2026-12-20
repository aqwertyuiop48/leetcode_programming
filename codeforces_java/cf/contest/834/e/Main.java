import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(new Scanner(System.in) instanceof Scanner sc && (Long) sc.nextLong() instanceof Long L && sc.next() instanceof String rs && (Integer) rs.length() instanceof Integer D
                && String.format("%0" + D + "d", L) instanceof String ls
                && (Integer) IntStream.range(0, D).filter(i -> ls.charAt(i) != rs.charAt(i)).findFirst().orElse(D) instanceof Integer P
                ? P - D == 0 ? (Object) 1 : (Integer) (D - P) instanceof Integer Dp && (Integer) (ls.charAt(P) - '0') instanceof Integer a && (Integer) (rs.charAt(P) - '0') instanceof Integer b
                && (Integer) (10 - (b - a - 1)) instanceof Integer K && IntStream.range(0, 10).filter(d -> d <= a || d >= b).toArray() instanceof int[] ad
                && (Integer) a instanceof Integer ia && (Integer) (a + 1) instanceof Integer ib
                && IntStream.range(0, Dp).map(t -> ls.charAt(P + t) - '0').toArray() instanceof int[] Lp && IntStream.range(0, Dp).map(t -> rs.charAt(P + t) - '0').toArray() instanceof int[] Rp
                && new int[10] instanceof int[] c && (c[0] = Dp) > 0 && new int[6] instanceof int[] s && new long[1] instanceof long[] cn
                && ((IntBinaryOperator) (nn, kk) -> (int) LongStream.rangeClosed(1, kk).reduce(1, (acc, i) -> acc * (nn - kk + i) / i)) instanceof IntBinaryOperator binom
                && IntStream.range(0, Integer.MAX_VALUE).anyMatch(z -> s[0] == 0 ? (c[ia] > 0 ? ((s[2] = K - 1) > 0 & (s[3] = c[K - 1] - (K - 1 == ia ? 1 : 0)) >= 0 & (s[4] = 1) > 0 & (s[0] = 1) > 0) && false : (s[0] = 3) < 0) : s[0] == 1 ? (s[4] == Dp ? (((s[0] = 6) > 0 & ++cn[0] > 0) && false) : s[3] == 0 ? ((--s[2]) >= 0 & (s[3] = c[s[2]] - (s[2] == ia ? 1 : 0)) >= 0) && false     : ad[s[2]] > Lp[s[4]] ? (((s[0] = 6) > 0 & ++cn[0] > 0) && false) : ad[s[2]] < Lp[s[4]] ? ((s[0] = 3) > 0 && false) : ((++s[4]) > 0 & (--s[3]) >= 0) && false) : s[0] == 3 ? (c[ib] > 0 ? ((s[2] = 0) == 0 & (s[3] = c[0] - (ib == 0 ? 1 : 0)) >= 0 & (s[4] = 1) > 0 & (s[0] = 4) > 0) && false : (s[0] = 6) < 0) : s[0] == 4 ? (s[4] == Dp ? (((s[0] = 6) > 0 & ++cn[0] > 0) && false) : s[3] == 0 ? ((++s[2]) > 0 & (s[3] = c[s[2]] - (s[2] == ib ? 1 : 0)) >= 0) && false     : ad[s[2]] < Rp[s[4]] ? (((s[0] = 6) > 0 & ++cn[0] > 0) && false) : ad[s[2]] > Rp[s[4]] ? ((s[0] = 6) > 0 && false) : ((++s[4]) > 0 & (--s[3]) >= 0) && false) : s[0] == 5 ? (++cn[0] > 0 && (s[0] = 6) > 0 && false) : (s[1] >= 0 && c[s[1]] == 0 ? (--s[1]) < 99 && false : s[1] < 0 ? true     : ((s[5] = c[K - 1]) >= 0 & (c[K - 1] = 0) == 0 & (--c[s[1]]) >= 0 & (c[s[1] + 1] = s[5] + 1) > 0 & (s[1] = s[1] + 1 < K - 1 ? s[1] + 1 : s[1]) >= 0 & (s[0] = 0) == 0) && false))
                ? (Object) (binom.applyAsInt(Dp + 9, 9) - binom.applyAsInt(Dp + K - 1, K - 1) + cn[0]) : "" : "");
    }
}
