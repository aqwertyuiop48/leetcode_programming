import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.println(new Scanner(System.in) instanceof Scanner sc && (Integer) sc.nextInt() instanceof Integer n && sc.next() instanceof String s && IntStream.range(0, 26).map(i -> sc.nextInt()).toArray() instanceof int[] a
                && new long[n + 1] instanceof long[] w && new int[n + 1] instanceof int[] mn && (w[0] = 1) > 0 && new int[1] instanceof int[] mx
                && IntStream.rangeClosed(1, n).allMatch(i -> (mn[i] = Integer.MAX_VALUE) > 0 && new int[]{Integer.MAX_VALUE} instanceof int[] lim
                        && IntStream.iterate(i - 1, j -> j >= 0 && (lim[0] = Math.min(lim[0], a[s.charAt(j) - 97])) >= i - j, j -> j - 1).allMatch(j -> (w[i] = (w[i] + w[j]) % 1000000007L) >= 0 && (mn[i] = Math.min(mn[i], mn[j] + 1)) > 0 && (mx[0] = Math.max(mx[0], i - j)) > 0))
                ? w[n] + "\n" + mx[0] + "\n" + mn[n] : "");
    }
}
