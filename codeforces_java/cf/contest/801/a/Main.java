import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.println(new Scanner(System.in).next() instanceof String s ? IntStream.range(0, 2 * s.length()).map(k -> (s.substring(0, k / 2) + (k % 2 == 0 ? "V" : "K") + s.substring(k / 2 + 1)) instanceof String t ? (int) IntStream.range(0, t.length() - 1).filter(j -> t.startsWith("VK", j)).count() : 0).max().getAsInt() : "");
    }
}
