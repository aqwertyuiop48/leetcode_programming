import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(Arrays.stream(new String(System.in.readAllBytes()).trim().split("\\s+")).mapToLong(Long::parseLong).toArray() instanceof long[] v
            ? (v[1] - v[0] >= 10 ? 0 : IntStream.rangeClosed(1, (int) (v[1] - v[0])).mapToLong(i -> (v[0] + i) % 10).reduce(1L, (x, y) -> x * y % 10))
            : "");
    }
}
