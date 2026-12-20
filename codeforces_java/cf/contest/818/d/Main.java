import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(new StringTokenizer(new String(System.in.readAllBytes())) instanceof StringTokenizer tk && (Integer) Integer.parseInt(tk.nextToken()) instanceof Integer n && (Integer) Integer.parseInt(tk.nextToken()) instanceof Integer A
                && new int[1000002] instanceof int[] c
                && IntStream.range(0, n).allMatch(i -> (Integer) Integer.parseInt(tk.nextToken()) instanceof Integer x && (x - A == 0 ? ++c[A] > 0 : (c[x] < c[A] ? (c[x] = -1000000000) < 0 : ++c[x] > 0)))
                ? IntStream.rangeClosed(1, 1000000).filter(x -> x - A != 0 && c[x] >= c[A]).findFirst().orElse(-1) : "");
    }
}
