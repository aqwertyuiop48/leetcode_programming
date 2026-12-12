import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.println(new Scanner(System.in) instanceof Scanner sc && sc.nextInt() > 0 && sc.next() instanceof String s && new int[]{1, 0, 0} instanceof int[] st
                && s.chars().allMatch(c -> (Integer) (c == 'R' ? 1 : c == 'L' ? -1 : 0) instanceof Integer h && (Integer) (c == 'U' ? 1 : c == 'D' ? -1 : 0) instanceof Integer v
                        && ((h != 0 && st[1] != 0 && st[1] != h) || (v != 0 && st[2] != 0 && st[2] != v) ? st[0]++ + (st[1] = 0) + (st[2] = 0) : 0) >= 0
                        && (h != 0 ? (st[1] = h) : (st[2] = v)) != 5)
                ? st[0] : "");
    }
}
