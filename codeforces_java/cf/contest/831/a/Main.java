import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(new Scanner(System.in) instanceof Scanner sc && (Integer) sc.nextInt() instanceof Integer n
                && IntStream.range(0, n).map(i -> sc.nextInt()).toArray() instanceof int[] a
                && IntStream.range(0, n - 2).allMatch(i -> 1 - Integer.compare(a[i + 1], a[i]) <= 1 - Integer.compare(a[i + 2], a[i + 1]))
                ? "YES" : "NO");
    }
}
