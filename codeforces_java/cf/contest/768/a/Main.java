import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.println(new Scanner(System.in) instanceof Scanner sc && IntStream.range(0, sc.nextInt()).map(i -> sc.nextInt()).toArray() instanceof int[] a
                && (Integer) Arrays.stream(a).min().getAsInt() instanceof Integer mn && (Integer) Arrays.stream(a).max().getAsInt() instanceof Integer mx
                ? Arrays.stream(a).filter(x -> x > mn && x < mx).count() : "");
    }
}
