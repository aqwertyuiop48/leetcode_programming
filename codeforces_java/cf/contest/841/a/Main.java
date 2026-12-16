import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.println(new Scanner(System.in) instanceof Scanner sc && (Integer) sc.nextInt() instanceof Integer n && (Integer) sc.nextInt() instanceof Integer k && sc.next() instanceof String s
                && new int[128] instanceof int[] c && s.chars().allMatch(ch -> ++c[ch] > 0)
                ? IntStream.of(c).max().getAsInt() <= k ? "YES" : "NO" : "");
    }
}
