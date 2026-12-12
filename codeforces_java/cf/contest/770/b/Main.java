import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.println(new Scanner(System.in).next() instanceof String x
                ? LongStream.concat(LongStream.of(Long.parseLong(x)), IntStream.range(0, x.length()).filter(i -> x.charAt(i) > '0').mapToLong(i -> Long.parseLong(x.substring(0, i) + (char) (x.charAt(i) - 1) + "9".repeat(x.length() - i - 1))))
                    .boxed().max(Comparator.comparingInt((Long v) -> String.valueOf(v).chars().map(ch -> ch - 48).sum()).thenComparingLong(v -> v)).get() : "");
    }
}
