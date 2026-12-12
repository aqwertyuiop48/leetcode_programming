import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.println(new Scanner(System.in) instanceof Scanner sc && (Integer) sc.nextInt() instanceof Integer n && new int[2] instanceof int[] st
                ? IntStream.range(0, n).map(i -> sc.nextInt()).filter(x -> x >= 4 ? ++st[0] == 3 && (st[0] = 0) == 0 : (st[0] = 0) < 0).count() : "");
    }
}
