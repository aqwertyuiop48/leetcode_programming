import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(new StringTokenizer(new String(System.in.readAllBytes())) instanceof StringTokenizer tk && (Integer) Integer.parseInt(tk.nextToken()) instanceof Integer n
                && IntStream.range(0, n * n).map(i -> Integer.parseInt(tk.nextToken())).toArray() instanceof int[] a
                ? (IntStream.range(0, n * n).allMatch(i -> a[i] == 1 || IntStream.range(0, n * n).anyMatch(z -> a[i / n * n + z / n] + a[z % n * n + i % n] == a[i])) ? "Yes" : "No") : "");
    }
}
