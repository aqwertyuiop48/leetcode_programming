import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.print(Integer.valueOf(new Scanner(System.in).nextInt()) instanceof Integer n
            && IntStream.rangeClosed(1, n).filter(i -> n == 1 || (n % 4 == 0 ? i % 4 == 0 || i % 4 == 1
                : n % 4 == 3 ? i % 4 == 0 || i % 4 == 3
                : n % 4 == 1 ? i >= 2 && (i % 4 == 2 || i % 4 == 1)
                : i == 1 || i >= 3 && (i % 4 == 3 || i % 4 == 2))).toArray() instanceof int[] s
            ? (n % 4 == 0 || n % 4 == 3 ? 0 : 1) + "\n" + s.length + " " + Arrays.stream(s).mapToObj(String::valueOf).collect(Collectors.joining(" ")) : "");
    }
}
