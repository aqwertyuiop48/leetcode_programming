import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(new Scanner(System.in) instanceof Scanner sc && (Integer) sc.nextInt() instanceof Integer k && (Integer) sc.nextInt() instanceof Integer n
                && new int[1] instanceof int[] s
                && IntStream.range(0, k).map(i -> s[0] += sc.nextInt()).distinct().sorted().toArray() instanceof int[] p
                && IntStream.range(0, n).map(i -> sc.nextInt()).toArray() instanceof int[] b
                ? Arrays.stream(p).filter(q -> Arrays.stream(b).allMatch(v -> Arrays.binarySearch(p, v - b[0] + q) >= 0)).count() : "");
    }
}
