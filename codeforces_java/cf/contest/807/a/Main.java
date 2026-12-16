import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.print(new Scanner(System.in) instanceof Scanner sc && (Integer) sc.nextInt() instanceof Integer n && new int[2 * n] instanceof int[] o
                && IntStream.range(0, 2 * n).allMatch(i -> (o[i] = sc.nextInt()) >= 0)
                ? (IntStream.range(0, n).anyMatch(i -> o[2 * i] != o[2 * i + 1]) ? "rated" : IntStream.range(0, n - 1).allMatch(i -> o[2 * i] >= o[2 * i + 2]) ? "maybe" : "unrated") : "");
    }
}
