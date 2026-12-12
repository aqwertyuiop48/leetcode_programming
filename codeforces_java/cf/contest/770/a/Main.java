import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.println(new Scanner(System.in) instanceof Scanner sc && (Integer) sc.nextInt() instanceof Integer n && (Integer) sc.nextInt() instanceof Integer k
                ? IntStream.range(0, n).mapToObj(i -> String.valueOf((char) ('a' + i % k))).collect(Collectors.joining()) : "");
    }
}
