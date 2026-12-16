import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.println(new Scanner(System.in) instanceof Scanner sc && (Integer) sc.nextInt() instanceof Integer n && (Integer) sc.nextInt() instanceof Integer k && new int[2] instanceof int[] h
                ? IntStream.range(0, n).filter(i -> (h[0] += sc.nextInt()) > 0 && (h[1] += Math.min(8, h[0])) > 0 && (h[0] -= Math.min(8, h[0])) >= 0 && h[1] >= k).findFirst().orElse(-2) + 1 : "");
    }
}
