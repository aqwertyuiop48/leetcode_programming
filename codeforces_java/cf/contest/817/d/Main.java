import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(new StringTokenizer(new String(System.in.readAllBytes())) instanceof StringTokenizer tk && (Integer) Integer.parseInt(tk.nextToken()) instanceof Integer n
                && IntStream.range(0, n).map(i -> Integer.parseInt(tk.nextToken())).toArray() instanceof int[] a
                && new int[n] instanceof int[] st && new int[2] instanceof int[] k && new long[n] instanceof long[] f && new long[1] instanceof long[] tot
                && IntStream.range(0, 4 * n + 10).anyMatch(z -> (k[1] > 0 && (k[0] < n ? 1 : -1) * a[st[k[1] - 1]] <= (k[0] < n ? 1 : -1) * a[k[0] % n])
                        ? (--k[1] < 0)
                        : ((tot[0] += (f[k[0] % n] = (k[1] > 0 ? f[st[k[1] - 1]] : 0) + (long) (k[0] < n ? 1 : -1) * a[k[0] % n] * (k[0] % n - (k[1] > 0 ? st[k[1] - 1] : -1)))) > Long.MAX_VALUE
                        || (st[k[1]++] = k[0] % n) < 0 || (++k[0] == n ? (k[1] = 0) < 0 : k[0] >= 2 * n)))
                ? tot[0] : "");
    }
}
