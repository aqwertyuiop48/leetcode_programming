import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print((Integer) new Scanner(System.in).nextInt() instanceof Integer n
                ? (n + n / 2) + "\n" + IntStream.concat(IntStream.concat(IntStream.rangeClosed(1, n / 2).map(i -> 2 * i), IntStream.rangeClosed(1, (n + 1) / 2).map(i -> 2 * i - 1)), IntStream.rangeClosed(1, n / 2).map(i -> 2 * i)).mapToObj(Integer::toString).collect(Collectors.joining(" ")) : "");
    }
}
