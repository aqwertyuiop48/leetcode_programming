import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.print(new Scanner(System.in) instanceof Scanner a
                && Integer.valueOf(a.nextInt()) instanceof Integer f
                && Integer.valueOf(a.nextInt()) instanceof Integer i
                && Integer.valueOf(a.nextInt()) instanceof Integer t
                && new int[i] instanceof int[] kitten
                && IntStream.range(0, f).allMatch(j -> a.next() instanceof String s
                        && IntStream.range(0, i).allMatch(k -> (kitten[k] += s.charAt(k) == 'Y' ? 1 : 0) >= 0))
                ? IntStream.of(kitten).filter(x -> x >= t).count() : "");
    }
}
