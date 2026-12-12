import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(new String(System.in.readAllBytes()).trim() instanceof String s && (Integer) s.length() instanceof Integer n
                && new char[n + 1] instanceof char[] sm && (sm[n] = 'z' + 1) > 0
                && IntStream.iterate(n - 1, i -> i >= 0, i -> i - 1).allMatch(i -> (sm[i] = (char) Math.min(s.charAt(i), sm[i + 1])) > 0)
                && new char[n] instanceof char[] stk && new char[n] instanceof char[] out && new int[]{0, 0} instanceof int[] p
                && IntStream.range(0, n).allMatch(i -> (stk[p[0]++] = s.charAt(i)) > 0
                        && IntStream.range(0, n).takeWhile(z -> p[0] > 0 && stk[p[0] - 1] <= sm[i + 1]).allMatch(z -> (out[p[1]++] = stk[--p[0]]) > 0))
                && IntStream.range(0, n).takeWhile(z -> p[0] > 0).allMatch(z -> (out[p[1]++] = stk[--p[0]]) > 0)
                ? new String(out) : "");
    }
}
