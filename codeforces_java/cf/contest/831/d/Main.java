import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(new Scanner(System.in) instanceof Scanner sc && (Integer) sc.nextInt() instanceof Integer n && (Integer) sc.nextInt() instanceof Integer k && (Integer) sc.nextInt() instanceof Integer p
                && IntStream.range(0, n).map(i -> sc.nextInt()).sorted().toArray() instanceof int[] a
                && IntStream.range(0, k).map(i -> sc.nextInt()).sorted().toArray() instanceof int[] b
                ? IntStream.rangeClosed(0, k - n).map(j -> IntStream.range(0, n).map(i -> Math.abs(a[i] - b[j + i]) + Math.abs(b[j + i] - p)).max().getAsInt()).min().getAsInt() : "");
    }
}
