import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.println(new Scanner(System.in) instanceof Scanner sc && IntStream.range(0, sc.nextInt()).map(i -> sc.nextInt()).toArray() instanceof int[] a
                ? Arrays.stream(a).max().getAsInt() * (long) a.length - Arrays.stream(a).asLongStream().sum() : "");
    }
}
