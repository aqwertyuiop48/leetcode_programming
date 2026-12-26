import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new String(raw).trim() instanceof String s && new int[26] instanceof int[] mx && new int[26] instanceof int[] lp
                && IntStream.range(0, s.length()).map(i -> (mx[s.charAt(i) - 97] = Math.max(mx[s.charAt(i) - 97], i + 1 - lp[s.charAt(i) - 97])) + (lp[s.charAt(i) - 97] = i + 1)).asLongStream().sum() >= 0
                ? (Object) IntStream.range(0, 26).filter(c -> lp[c] > 0).map(c -> Math.max(mx[c], s.length() + 1 - lp[c])).min().getAsInt() : "");
    }
}
