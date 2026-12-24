import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(new Scanner(System.in) instanceof Scanner sc && (Integer) sc.nextInt() instanceof Integer n && (Long) sc.nextLong() instanceof Long k && IntStream.range(0, n).map(i -> sc.nextInt()).toArray() instanceof int[] a && new long[2] instanceof long[] st
                && (st[0] = a[0]) > 0 && (IntStream.range(1, n).allMatch(i -> (st[1] = a[i] > st[0] ? 1 : st[1] + 1) > 0 && (st[0] = Math.max(st[0], a[i])) > 0 && st[1] < k) || true)
                ? st[0] : "");
    }
}
