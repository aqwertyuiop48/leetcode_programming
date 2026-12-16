import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.println(new Scanner(System.in) instanceof Scanner sc && (Integer) sc.nextInt() instanceof Integer k && sc.next() instanceof String n
                && new long[10] instanceof long[] c && new long[2] instanceof long[] h
                && n.chars().allMatch(ch -> ++c[ch - 48] > 0) && (h[0] = k - n.chars().map(ch -> ch - 48).sum()) > -1e18
                && IntStream.range(0, 9).allMatch(d -> h[0] <= 0 || ((h[1] += Math.min(c[(int) d], (h[0] + 8 - d) / (9 - d))) >= 0
                        & (h[0] -= Math.min(c[(int) d], (h[0] + 8 - d) / (9 - d)) * (9 - d)) > -1000000000000L))
                ? h[1] : "");
    }
}
