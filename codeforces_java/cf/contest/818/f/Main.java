
import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(new StringTokenizer(new String(System.in.readAllBytes())) instanceof StringTokenizer tk && (Integer) Integer.parseInt(tk.nextToken()) instanceof Integer q
                ? IntStream.range(0, q).mapToObj(i -> (Long) Long.parseLong(tk.nextToken()) instanceof Long n && (Long) (long) ((Math.sqrt(8.0 * n + 1) - 1) / 2) instanceof Long s0
                        && (Long) LongStream.of(s0 - 1, s0, s0 + 1, s0 + 2).filter(s -> s >= 1 && s <= n).map(s -> n - s + Math.min(s * (s - 1) / 2, n - s)).max().getAsLong() instanceof Long r ? r : "").map(String::valueOf).collect(Collectors.joining("\n")) : "");
    }
}
