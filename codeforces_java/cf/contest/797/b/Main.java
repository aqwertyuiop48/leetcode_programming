import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(new String(System.in.readAllBytes()).trim().split("\\s+") instanceof String[] t && (Integer) Integer.parseInt(t[0]) instanceof Integer n
                && IntStream.range(0, n).map(i -> Integer.parseInt(t[1 + i])).toArray() instanceof int[] a
                && (Long) Arrays.stream(a).filter(x -> x > 0).mapToLong(x -> x).sum() instanceof Long pos
                ? (pos % 2 != 0 ? pos : pos - Arrays.stream(a).filter(x -> Math.abs(x % 2) == 1).map(Math::abs).min().getAsInt()) : "");
    }
}
