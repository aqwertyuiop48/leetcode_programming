import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.println(new Scanner(System.in) instanceof Scanner sc && (Integer) sc.nextInt() instanceof Integer n && IntStream.range(0, n).map(i -> sc.nextInt()).toArray() instanceof int[] a
                ? IntStream.rangeClosed(0, n).map(s -> (int) IntStream.range(0, s).filter(i -> a[i] == 0).count() + (int) IntStream.range(s, n).filter(i -> a[i] == 1).count()).max().getAsInt() : "");
    }
}
