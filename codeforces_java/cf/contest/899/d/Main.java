import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.print(Integer.valueOf(new Scanner(System.in).nextInt()) instanceof Integer n
            && Long.valueOf(LongStream.rangeClosed(0, 10).filter(k -> Math.round(Math.pow(10, k)) <= 2L * n).max().getAsLong()) instanceof Long k
            && Long.valueOf(Math.round(Math.pow(10, k))) instanceof Long p
            ? k == 0 ? (long) n * (n - 1) / 2
                : LongStream.rangeClosed(0, 20).map(c -> Math.max(0, (c * p + p - 2) / 2 - Math.max(1, c * p + p - 1 - n) + 1)).sum()
            : "");
    }
}
