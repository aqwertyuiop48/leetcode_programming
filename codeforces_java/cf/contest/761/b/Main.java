import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.println(new Scanner(System.in) instanceof Scanner sc && (Integer) sc.nextInt() instanceof Integer n && (Integer) sc.nextInt() instanceof Integer L
                && IntStream.range(0, n).map(i -> sc.nextInt()).toArray() instanceof int[] a && IntStream.range(0, n).map(i -> sc.nextInt()).toArray() instanceof int[] b
                && IntStream.range(0, n).map(i -> ((a[(i + 1) % n] - a[i]) % L + L) % L).toArray() instanceof int[] da && IntStream.range(0, n).map(i -> ((b[(i + 1) % n] - b[i]) % L + L) % L).toArray() instanceof int[] db
                ? IntStream.range(0, n).anyMatch(s -> IntStream.range(0, n).allMatch(i -> da[i] == db[(i + s) % n])) ? "YES" : "NO" : "");
    }
}
