import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.println(new Scanner(System.in) instanceof Scanner sc && (Integer) sc.nextInt() instanceof Integer n && (Long) sc.nextLong() instanceof Long k
                && IntStream.range(0, n).mapToObj(i -> sc.nextLong()).collect(Collectors.groupingBy(x -> x, Collectors.counting())) instanceof Map<Long, Long> g
                ? g.entrySet().stream().mapToLong(e -> k == 0 ? e.getValue() * (e.getValue() - 1) / 2 : e.getValue() * g.getOrDefault(e.getKey() + k, 0L)).sum() : "");
    }
}
