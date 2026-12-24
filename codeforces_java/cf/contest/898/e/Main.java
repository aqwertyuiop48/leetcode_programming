import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(Arrays.stream(new String(System.in.readAllBytes()).trim().split("\\s+")).mapToInt(Integer::parseInt).toArray() instanceof int[] v
            && Integer.valueOf(v[0]) instanceof Integer n
            && IntStream.rangeClosed(1, n).map(i -> (int) Math.sqrt(v[i])).toArray() instanceof int[] r
            && Long.valueOf(IntStream.rangeClosed(1, n).filter(i -> r[i - 1] * r[i - 1] == v[i]).count()) instanceof Long sq
            ? IntStream.rangeClosed(1, n)
                .filter(i -> (r[i - 1] * r[i - 1] == v[i]) == (sq * 2 > n))
                .map(i -> sq * 2 > n ? (v[i] == 0 ? 2 : 1) : Math.min(v[i] - r[i - 1] * r[i - 1], (r[i - 1] + 1) * (r[i - 1] + 1) - v[i]))
                .sorted().limit(Math.abs(sq - n / 2)).asLongStream().sum()
            : "");
    }
}
