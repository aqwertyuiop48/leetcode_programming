import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.println(new Scanner(System.in) instanceof Scanner sc && (Long) sc.nextLong() instanceof Long n && (Long) sc.nextLong() instanceof Long m
                && new long[]{0, 2000000000L} instanceof long[] lr
                && IntStream.range(0, 64).allMatch(z -> (Long) ((lr[0] + lr[1]) / 2) instanceof Long mid && (m + mid * (mid + 1) / 2 >= n ? (lr[1] = mid) : (lr[0] = mid + 1)) >= 0)
                ? (n <= m ? n : m + lr[0]) : "");
    }
}
