import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(new String(System.in.readAllBytes()).trim().split("\\s+") instanceof String[] t && (Integer) Integer.parseInt(t[0]) instanceof Integer n && t[1] instanceof String s && (Integer) Integer.parseInt(t[2]) instanceof Integer q
                && new int[26 * (n + 1)] instanceof int[] tb
                && IntStream.range(0, 26).allMatch(c -> IntStream.concat(IntStream.of(-1), IntStream.concat(IntStream.range(0, n).filter(i -> s.charAt(i) - 'a' != c), IntStream.of(n))).toArray() instanceof int[] arr
                        && IntStream.rangeClosed(0, n).allMatch(m -> (tb[c * (n + 1) + m] = m >= arr.length - 2 ? n : IntStream.range(0, arr.length - 1 - m).map(i -> arr[i + m + 1] - arr[i] - 1).max().getAsInt()) >= 0))
                ? IntStream.range(0, q).mapToObj(j -> String.valueOf(tb[(t[4 + 2 * j].charAt(0) - 'a') * (n + 1) + Integer.parseInt(t[3 + 2 * j])])).collect(Collectors.joining("\n")) : "");
    }
}
