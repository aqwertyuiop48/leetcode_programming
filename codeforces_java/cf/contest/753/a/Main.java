import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.println((Integer) new Scanner(System.in).nextInt() instanceof Integer n && (Integer) (int) IntStream.rangeClosed(1, 200).filter(k -> k * (k + 1) / 2 <= n).count() instanceof Integer k
                ? k + "\n" + IntStream.rangeClosed(1, k).map(i -> i < k ? i : n - k * (k - 1) / 2).mapToObj(String::valueOf).collect(Collectors.joining(" ")) : "");
    }
}
