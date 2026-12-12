import java.math.BigInteger;
import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(new String(System.in.readAllBytes()).trim() instanceof String s && (Integer) s.length() instanceof Integer n
                && new long[2 * n + 1] instanceof long[] f && new long[2 * n + 1] instanceof long[] g && (f[0] = 1) > 0
                && IntStream.rangeClosed(1, 2 * n).allMatch(i -> (f[i] = f[i - 1] * i % 1000000007) > 0)
                && (g[2 * n] = BigInteger.valueOf(f[2 * n]).modInverse(BigInteger.valueOf(1000000007)).longValue()) > 0
                && IntStream.iterate(2 * n, i -> i >= 1, i -> i - 1).allMatch(i -> (g[i - 1] = g[i] * i % 1000000007) > 0)
                && new int[]{0, (int) s.chars().filter(c -> c == ')').count()} instanceof int[] st
                ? IntStream.range(0, n).filter(i -> s.charAt(i) == '(' ? ++st[0] > 0 : --st[1] < Integer.MAX_VALUE).filter(i -> s.charAt(i) == '(')
                        .mapToLong(i -> st[1] < 1 ? 0 : f[st[0] + st[1] - 1] * g[st[0]] % 1000000007 * g[st[1] - 1] % 1000000007).sum() % 1000000007 : "");
    }
}
