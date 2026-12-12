import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.println(new Scanner(System.in) instanceof Scanner sc && (Integer) sc.nextInt() instanceof Integer n && IntStream.range(0, n).map(i -> sc.nextInt()).toArray() instanceof int[] a
                ? Arrays.stream(a).allMatch(x -> x == 0) ? "NO" : Arrays.stream(a).sum() != 0 ? "YES\n1\n1 " + n
                    : (Integer) IntStream.range(0, n).filter(i -> a[i] != 0).findFirst().getAsInt() instanceof Integer i ? "YES\n2\n1 " + (i + 1) + "\n" + (i + 2) + " " + n : "" : "");
    }
}
