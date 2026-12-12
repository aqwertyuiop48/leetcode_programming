import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(new String(System.in.readAllBytes()).trim().split("\\s+") instanceof String[] t && (Integer) Integer.parseInt(t[0]) instanceof Integer n && new int[6] instanceof int[] d
                && IntStream.range(0, 2 * n).allMatch(i -> (d[Integer.parseInt(t[1 + i])] += i < n ? 1 : -1) > -999)
                ? (Arrays.stream(d).anyMatch(x -> x % 2 != 0) ? -1 : Arrays.stream(d).map(x -> Math.max(x, 0) / 2).sum()) : "");
    }
}
