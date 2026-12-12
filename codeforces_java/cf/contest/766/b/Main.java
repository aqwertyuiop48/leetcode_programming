import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.println(new Scanner(System.in) instanceof Scanner sc && IntStream.range(0, sc.nextInt()).mapToLong(i -> sc.nextLong()).sorted().toArray() instanceof long[] a
                ? IntStream.range(0, a.length - 2).anyMatch(i -> a[i] + a[i + 1] > a[i + 2]) ? "YES" : "NO" : "");
    }
}
