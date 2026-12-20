import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(new Scanner(System.in) instanceof Scanner sc && (Integer) sc.nextInt() instanceof Integer a && (Integer) sc.nextInt() instanceof Integer b && (Integer) sc.nextInt() instanceof Integer lo0 && (Integer) sc.nextInt() instanceof Integer hi0
                && (Integer) (lo0 - 1) instanceof Integer lo && (Integer) (hi0 - 1) instanceof Integer hi
                && (Integer) (lo < a ? 0 : 1 + (lo - a) / (a + b)) instanceof Integer kl && (Integer) (hi < a ? 0 : 1 + (hi - a) / (a + b)) instanceof Integer kr && (Integer) (a + b + 3) instanceof Integer V
                && ((IntBinaryOperator) (k, x) -> IntStream.range(0, k == 0 ? a : a + b).filter(j -> (k == 0 ? j : a + (k - 1) * (a + b) + j) >= lo && (k == 0 ? j : a + (k - 1) * (a + b) + j) <= hi)
                .map(j -> 1 << (k == 0 ? j : j < a ? x : (j - a) + (x <= j - a ? 1 : 0))).reduce(0, (u, w) -> u | w)) instanceof IntBinaryOperator mk
                && IntStream.range(0, V).map(x -> mk.applyAsInt(kl, x)).toArray() instanceof int[] m1
                && IntStream.range(0, V).map(x -> kr - kl != 0 ? mk.applyAsInt(kr, x) : 0).toArray() instanceof int[] m2
                && IntStream.range(0, V).map(x -> kr - kl > 1 ? mk.applyAsInt(Math.max(kl + 1, 1), x) : 0).toArray() instanceof int[] m3
                ? IntStream.range(0, V * V * V).map(i -> Integer.bitCount(m1[i / V / V] | m2[i / V % V] | m3[i % V])).min().getAsInt() : "");
    }
}
