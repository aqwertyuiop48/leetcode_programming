
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.println(new Scanner(System.in) instanceof Scanner sc && (Integer) sc.nextInt() instanceof Integer n && (Integer) sc.nextInt() instanceof Integer k0 && (Integer) Math.min(k0, n - k0) instanceof Integer k
                && new int[n + 1] instanceof int[] bit && new long[]{1, 0} instanceof long[] st && new int[1] instanceof int[] cu
                && (IntToLongFunction) (a -> IntStream.range(0, 21).filter(q -> (a >> q & 1) == 1).mapToLong(q -> bit[(a >> q) << q]).sum()) instanceof IntToLongFunction pf
                && (IntPredicate) (a -> IntStream.range(0, 22).anyMatch(q -> (cu[0] = q == 0 ? a : cu[0]) > n || ((++bit[cu[0]] < 0) | ((cu[0] += cu[0] & -cu[0]) < 0))) || true) instanceof IntPredicate up
                ? IntStream.range(0, n).mapToObj(i -> (Integer) (int) st[1] instanceof Integer x && (Integer) ((x + k) % n) instanceof Integer y
                        && (Long) (x < y ? pf.applyAsLong(y) - pf.applyAsLong(x + 1) : pf.applyAsLong(n) - pf.applyAsLong(x + 1) + pf.applyAsLong(y)) instanceof Long cr
                        && up.test(x + 1) && up.test(y + 1)
                        && (st[1] = y) >= 0 ? String.valueOf(st[0] += cr + 1) : "").collect(Collectors.joining(" ")) : "");
    }
}
