import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(new Scanner(System.in) instanceof Scanner sc && Integer.valueOf(sc.nextInt()) instanceof Integer n && Integer.valueOf(sc.nextInt()) instanceof Integer m && Integer.valueOf(sc.nextInt()) instanceof Integer c
            && new int[n + 2] instanceof int[] a
            && IntStream.range(0, m).anyMatch(i -> Integer.valueOf(sc.nextInt()) instanceof Integer x
                && Integer.valueOf(x * 2 <= c ? IntStream.rangeClosed(1, n).filter(j -> a[j] == 0 || a[j] > x).findFirst().getAsInt()
                    : IntStream.rangeClosed(1, n).map(j -> n + 1 - j).filter(j -> a[j] == 0 || a[j] < x).findFirst().getAsInt()) instanceof Integer pos
                && (a[pos] = x) > 0 && !System.out.printf("%d\n", pos).checkError() && IntStream.rangeClosed(1, n).noneMatch(j -> a[j] == 0)) ? "" : "");
    }
}
