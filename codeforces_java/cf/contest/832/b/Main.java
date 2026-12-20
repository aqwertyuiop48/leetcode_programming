import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(new Scanner(System.in) instanceof Scanner sc && sc.next() instanceof String g && sc.next() instanceof String p && (Integer) sc.nextInt() instanceof Integer q
                && (Integer) p.length() instanceof Integer m && (Integer) p.indexOf('*') instanceof Integer si
                && ((IntBinaryOperator) (x, y) -> x == '?' ? (g.indexOf(y) >= 0 ? 1 : 0) : x == y ? 1 : 0) instanceof IntBinaryOperator mt
                ? IntStream.range(0, q).mapToObj(z -> sc.next() instanceof String t && (Integer) t.length() instanceof Integer len
                        && (si < 0 ? len - m == 0 : len >= m - 1)
                        && IntStream.range(0, si < 0 ? m : si).allMatch(i -> mt.applyAsInt(p.charAt(i), t.charAt(i)) == 1)
                        && (si < 0 || IntStream.range(si + 1, m).allMatch(j -> mt.applyAsInt(p.charAt(j), t.charAt(len - m + j)) == 1)
                        && IntStream.range(si, len - (m - si - 1)).allMatch(i -> g.indexOf(t.charAt(i)) < 0)) ? "YES" : "NO").collect(Collectors.joining("\n")) : "");
    }
}
