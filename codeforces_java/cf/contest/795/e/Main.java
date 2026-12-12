import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.println(new Scanner(System.in) instanceof Scanner sc && sc.next() instanceof String s && (Long) sc.nextLong() instanceof Long m && (Integer) s.length() instanceof Integer n
                && new long[n + 1] instanceof long[] pre && new long[n + 1] instanceof long[] suf && new long[n + 1] instanceof long[] pw && (pw[0] = 1 % m) >= 0
                && IntStream.range(0, n).allMatch(i -> (pre[i + 1] = (pre[i] * 10 + s.charAt(i) - 48) % m) >= 0 && (pw[i + 1] = pw[i] * 10 % m) >= 0)
                && IntStream.iterate(n - 1, i -> i >= 0, i -> i - 1).allMatch(i -> (suf[i] = ((s.charAt(i) - 48) * pw[n - 1 - i] + suf[i + 1]) % m) >= 0)
                ? IntStream.range(0, n).filter(i -> s.charAt(i) != '0').mapToLong(i -> (suf[i] * pw[i] + pre[i]) % m).min().getAsLong() : "");
    }
}
