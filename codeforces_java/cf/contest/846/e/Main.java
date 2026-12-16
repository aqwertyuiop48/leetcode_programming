import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(new java.io.BufferedReader(new java.io.InputStreamReader(System.in)).lines().collect(Collectors.joining(" ")) instanceof String all
                && new StringTokenizer(all) instanceof StringTokenizer tk && (Integer) Integer.parseInt(tk.nextToken()) instanceof Integer n
                && IntStream.range(0, n).mapToLong(i -> Long.parseLong(tk.nextToken())).toArray() instanceof long[] b
                && IntStream.range(0, n).mapToLong(i -> Long.parseLong(tk.nextToken())).toArray() instanceof long[] a
                && new int[n] instanceof int[] par && new long[n] instanceof long[] kk
                && IntStream.range(1, n).allMatch(i -> (par[i] = Integer.parseInt(tk.nextToken()) - 1) >= 0 && (kk[i] = Long.parseLong(tk.nextToken())) > 0)
                && new boolean[1] instanceof boolean[] bad
                && (IntStream.range(1, n).map(i -> n - i).anyMatch(i -> b[i] >= a[i] ? (b[par[i]] += b[i] - a[i]) < 0
                        : (a[i] - b[i]) > 400000000000000000L / kk[i] ? (bad[0] = true) : (a[par[i]] += (a[i] - b[i]) * kk[i]) > 400000000000000000L && (bad[0] = true)) || true)
                ? !bad[0] && b[0] >= a[0] ? "YES" : "NO" : "");
    }
}
