import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(new StringTokenizer(new String(System.in.readAllBytes())) instanceof StringTokenizer tk && (Integer) Integer.parseInt(tk.nextToken()) instanceof Integer n
                && IntStream.range(0, n).map(i -> Integer.parseInt(tk.nextToken())).sorted().toArray() instanceof int[] a
                && (Long) IntStream.range(0, n).filter(i -> a[i] == a[2]).count() instanceof Long c
                ? (a[0] == a[2] ? c * (c - 1) * (c - 2) / 6 : a[1] == a[2] ? c * (c - 1) / 2 : c) : "");
    }
}
