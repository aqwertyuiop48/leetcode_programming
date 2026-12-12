import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.println(new Scanner(System.in) instanceof Scanner sc
                ? IntStream.range(0, sc.nextInt()).mapToObj(i -> new long[]{sc.nextLong(), sc.nextLong(), sc.nextLong(), sc.nextLong()} instanceof long[] v
                        ? String.valueOf(v[2] == v[3] ? (v[0] == v[1] ? 0 : -1) : v[2] == 0 ? (v[0] == 0 ? 0 : -1)
                            : LongStream.iterate(1L << 31, b -> b > 0, b -> b >> 1).reduce(1L << 32, (t, b) -> t - b >= 1 && v[3] * (t - b) >= v[1] && v[2] * (t - b) >= v[0] && v[3] * (t - b) - v[1] >= v[2] * (t - b) - v[0] ? t - b : t) * v[3] - v[1]) : "").collect(Collectors.joining("\n")) : "");
    }
}
