import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(new Scanner(System.in) instanceof Scanner sc && Integer.valueOf(sc.nextInt()) instanceof Integer n
            && ((IntBinaryOperator) (a, b) -> System.out.printf("? %d %d\n", a, b) != null ? sc.nextInt() : 0) instanceof IntBinaryOperator ask
            && IntStream.range(0, n).map(i -> ask.applyAsInt(0, i)).toArray() instanceof int[] r
            && IntStream.range(0, n).map(i -> i == 0 ? r[0] : ask.applyAsInt(i, 0)).toArray() instanceof int[] c
            && IntStream.range(0, n).filter(x -> IntStream.range(0, n).allMatch(i -> (c[i] ^ r[0] ^ x) < n && (r[c[i] ^ r[0] ^ x] ^ x) == i)).toArray() instanceof int[] ok
            ? "!\n" + ok.length + "\n" + IntStream.range(0, n).mapToObj(i -> String.valueOf(c[i] ^ r[0] ^ ok[0])).collect(Collectors.joining(" ")) + "\n" : "");
    }
}
