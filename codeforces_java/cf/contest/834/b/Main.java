import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(new Scanner(System.in) instanceof Scanner sc && (Integer) sc.nextInt() instanceof Integer n && (Integer) sc.nextInt() instanceof Integer k && sc.next() instanceof String s
                && new int[n + 2] instanceof int[] d && new int[1] instanceof int[] c
                && IntStream.range('A', 'Z' + 1).filter(ch -> s.indexOf(ch) >= 0).allMatch(ch -> (d[s.indexOf(ch)]++ | 1) != 0 && (d[s.lastIndexOf(ch) + 1]-- | 1) != 0)
                ? IntStream.range(0, n).map(i -> c[0] += d[i]).max().getAsInt() > k ? "YES" : "NO" : "");
    }
}
