import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.println(new Scanner(System.in) instanceof Scanner sc && (Integer) sc.nextInt() instanceof Integer n && IntStream.rangeClosed(0, n).toArray() instanceof int[] d
                && (IntUnaryOperator) (x -> Stream.iterate(x, y -> d[y] != y, y -> d[y]).reduce(x, (a, b) -> b) instanceof Integer y ? d[y] : 0) instanceof IntUnaryOperator F
                ? (Long) IntStream.rangeClosed(1, n).filter(i -> (Integer) F.applyAsInt(i) instanceof Integer a && (Integer) F.applyAsInt(sc.nextInt()) instanceof Integer b && a - b != 0 && (d[a] = b) >= 0).count() instanceof Long u ? n - u : "" : "");
    }
}
