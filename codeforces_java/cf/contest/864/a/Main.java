import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(new Scanner(System.in) instanceof Scanner sc && (Integer) sc.nextInt() instanceof Integer n
                && IntStream.range(0, n).map(i -> sc.nextInt()).sorted().toArray() instanceof int[] a
                && IntStream.of(a).distinct().toArray() instanceof int[] d
                ? d.length == 2 && IntStream.of(a).filter(v -> v == d[0]).count() * 2 == n ? "YES\n" + d[0] + " " + d[1] : "NO" : "");
    }
}
