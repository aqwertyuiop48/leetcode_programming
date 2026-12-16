import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.println(new Scanner(System.in) instanceof Scanner sc && sc.next() instanceof String s
                && s.chars().map(c -> c - 48).toArray() instanceof int[] t
                ? IntStream.range(0, 1000000).filter(x -> x / 1000 % 10 + x / 10000 % 10 + x / 100000 == x % 10 + x / 10 % 10 + x / 100 % 10)
                        .map(x -> (x / 100000 != t[0] ? 1 : 0) + (x / 10000 % 10 != t[1] ? 1 : 0) + (x / 1000 % 10 != t[2] ? 1 : 0) + (x / 100 % 10 != t[3] ? 1 : 0) + (x / 10 % 10 != t[4] ? 1 : 0) + (x % 10 != t[5] ? 1 : 0)).min().getAsInt() : "");
    }
}
