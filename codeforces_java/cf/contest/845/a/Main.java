import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.println(new Scanner(System.in) instanceof Scanner sc && (Integer) sc.nextInt() instanceof Integer n
                && IntStream.range(0, 2 * n).map(i -> sc.nextInt()).sorted().toArray() instanceof int[] a
                ? a[n - 1] < a[n] ? "YES" : "NO" : "");
    }
}
