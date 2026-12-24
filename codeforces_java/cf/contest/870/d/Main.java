import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(new Scanner(System.in) instanceof Scanner sc
            && Integer.valueOf(sc.nextInt()) instanceof Integer n
            && IntStream.range(0, n).map(i -> System.out.printf("? 0 %d%n", i).checkError() ? 0 : sc.nextInt()).toArray() instanceof int[] q0
            && IntStream.range(0, n).map(i -> i == 0 ? q0[0] : System.out.printf("? %d 0%n", i).checkError() ? 0 : sc.nextInt()).toArray() instanceof int[] r
            && IntStream.range(0, n).filter(x -> IntStream.range(0, n).allMatch(i -> (q0[i] ^ x) < n && (r[i] ^ q0[0] ^ x) < n && (q0[(r[i] ^ q0[0] ^ x)] ^ x) == i)).toArray() instanceof int[] good
            ? "!\n" + good.length + "\n" + IntStream.range(0, n).mapToObj(i -> String.valueOf(r[i] ^ q0[0] ^ good[0])).collect(Collectors.joining(" "))
            : "");
    }
}
