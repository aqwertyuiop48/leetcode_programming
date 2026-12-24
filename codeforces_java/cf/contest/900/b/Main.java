import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.print(new Scanner(System.in) instanceof Scanner s
            && Integer.valueOf(s.nextInt()) instanceof Integer a
            && Integer.valueOf(s.nextInt()) instanceof Integer b
            && Integer.valueOf(s.nextInt()) instanceof Integer c
            && new int[]{a % b} instanceof int[] r
            ? IntStream.rangeClosed(1, b + 1).filter(i -> (r[0] *= 10) / b == c | (r[0] %= b) < 0).findFirst().orElse(-1) : "");
    }
}
