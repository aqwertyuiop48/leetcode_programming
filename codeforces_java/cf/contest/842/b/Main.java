import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.println(new Scanner(System.in) instanceof Scanner sc && (Long) sc.nextLong() instanceof Long R && (Long) sc.nextLong() instanceof Long d
                && (Integer) sc.nextInt() instanceof Integer n
                ? IntStream.range(0, n).filter(i -> (Long) sc.nextLong() instanceof Long x && (Long) sc.nextLong() instanceof Long y && (Long) sc.nextLong() instanceof Long r
                        && R - r >= 0 && x * x + y * y <= (R - r) * (R - r) && x * x + y * y >= (R - d + r) * (R - d + r)).count() : "");
    }
}
