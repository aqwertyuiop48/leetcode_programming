import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.print(new Scanner(System.in) instanceof Scanner sc && (Integer) sc.nextInt() instanceof Integer a && (Integer) sc.nextInt() instanceof Integer b && (Integer) sc.nextInt() instanceof Integer l && (Integer) sc.nextInt() instanceof Integer r
                && (Integer) (a + b) instanceof Integer P && (Integer) (l - 1 >= a + P ? l - 1 - ((l - 1 - a) / P - 1) * P : l - 1) instanceof Integer lo
                && (Integer) Math.min(r - 1 - (l - 1 - lo), lo + 2 * P + 1 - 1) instanceof Integer hi && (Integer) Math.min(26, 2 * a + 3) instanceof Integer V
                && new int[a + (hi / P + 3) * P] instanceof int[] s && IntStream.range(0, a).allMatch(i -> (s[i] = i) >= 0) && new int[]{99} instanceof int[] bst
                && ((IntUnaryOperator) e -> Integer.bitCount(IntStream.rangeClosed(lo, e).map(i -> 1 << s[i]).reduce(0, (u, v) -> u | v))) instanceof IntUnaryOperator cnt
                && new IntPredicate[1] instanceof IntPredicate[] f
                && (f[0] = k -> (Integer) (a + k * P) instanceof Integer p
                        && (p > hi ? (bst[0] = Math.min(bst[0], cnt.applyAsInt(hi))) > 0
                                : IntStream.range(0, p + P - 1 < lo ? 1 : V).map(j -> (s[p - 1] + j) % V).allMatch(x -> IntStream.range(p, p + b).allMatch(i -> (s[i] = x) >= 0)
                                        && IntStream.range(0, 26).filter(c -> IntStream.range(p + b - a, p + b).noneMatch(i -> s[i] == c)).limit(a).toArray() instanceof int[] t
                                        && IntStream.range(0, a).allMatch(j -> (s[p + b + j] = t[j]) >= 0)
                                        && (cnt.applyAsInt(Math.min(hi, p + P - 1)) >= bst[0] || f[0].test(k + 1))))) != null
                && f[0].test(0)
                ? bst[0] : "");
    }
}
