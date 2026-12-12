import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.println(new Scanner(System.in) instanceof Scanner sc && (Long) sc.nextLong() instanceof Long n && (Integer) sc.nextInt() instanceof Integer k
                && LongStream.iterate(1, d -> d * d <= n, d -> d + 1).filter(d -> n % d == 0).toArray() instanceof long[] s
                && LongStream.concat(Arrays.stream(s), IntStream.range(0, s.length).map(i -> s.length - 1 - i).mapToLong(i -> n / s[i]).filter(x -> x * x != n)).toArray() instanceof long[] all
                ? k <= all.length ? all[k - 1] : -1 : "");
    }
}
