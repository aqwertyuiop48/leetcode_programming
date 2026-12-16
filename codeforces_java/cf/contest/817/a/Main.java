import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(new StringTokenizer(new String(System.in.readAllBytes())) instanceof StringTokenizer tk && IntStream.range(0, 6).mapToLong(i -> Long.parseLong(tk.nextToken())).toArray() instanceof long[] a
                && (Long) Math.abs(a[2] - a[0]) instanceof Long dx && (Long) Math.abs(a[3] - a[1]) instanceof Long dy
                ? (dx % a[4] == 0 && dy % a[5] == 0 && (dx / a[4] - dy / a[5]) % 2 == 0 ? "YES" : "NO") : "");
    }
}
