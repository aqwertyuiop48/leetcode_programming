import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.println(new Scanner(System.in) instanceof Scanner sc && (Integer) sc.nextInt() instanceof Integer n && IntStream.range(0, n).map(i -> sc.nextInt()).toArray() instanceof int[] c
                && IntStream.rangeClosed(0, n + 1).map(i -> i < 1 || i > n ? 0 : c[i - 1] - (i < n ? c[i] : 0)).toArray() instanceof int[] ge && new int[1] instanceof int[] t
                ? IntStream.rangeClosed(1, n).boxed().flatMap(L -> IntStream.range(0, ge[L] - ge[L + 1]).mapToObj(z -> String.valueOf((char) ('a' + t[0]++ % 26)).repeat(L))).collect(Collectors.joining()) : "");
    }
}
