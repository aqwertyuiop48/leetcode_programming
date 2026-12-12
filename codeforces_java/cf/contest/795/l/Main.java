import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.println(new Scanner(System.in) instanceof Scanner sc && (Integer) sc.nextInt() instanceof Integer n && (Integer) sc.nextInt() instanceof Integer k && sc.next() instanceof String s
                && new int[n] instanceof int[] lf && IntStream.range(0, n).allMatch(i -> (lf[i] = s.charAt(i) == '0' ? i : lf[i - 1]) >= 0)
                && (IntPredicate) (D -> new int[]{0, 1} instanceof int[] p && IntStream.range(0, n).takeWhile(z -> p[0] < n - 1).allMatch(z -> (Integer) lf[Math.min(n - 1, p[0] + D + 1)] instanceof Integer nx && nx > p[0] && (p[0] = nx) >= 0 && ++p[1] <= k)) instanceof IntPredicate ok
                ? IntStream.iterate(1 << 18, b -> b > 0, b -> b >> 1).reduce(n, (x, b) -> x - b >= 0 && ok.test(x - b) ? x - b : x) : "");
    }
}
