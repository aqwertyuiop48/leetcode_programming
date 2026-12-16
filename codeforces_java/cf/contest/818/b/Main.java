import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(new StringTokenizer(new String(System.in.readAllBytes())) instanceof StringTokenizer tk && (Integer) Integer.parseInt(tk.nextToken()) instanceof Integer n && (Integer) Integer.parseInt(tk.nextToken()) instanceof Integer m
                && IntStream.range(0, m).map(i -> Integer.parseInt(tk.nextToken())).toArray() instanceof int[] l && new int[n + 1] instanceof int[] a && new boolean[n + 2] instanceof boolean[] u
                && IntStream.range(0, m - 1).allMatch(i -> (Integer) ((l[i + 1] - l[i] + n) % n == 0 ? n : (l[i + 1] - l[i] + n) % n) instanceof Integer d && (a[l[i]] == 0 || a[l[i]] == d) && (a[l[i]] = d) > 0)
                && IntStream.rangeClosed(1, n).filter(i -> a[i] > 0).map(i -> a[i]).distinct().count() == IntStream.rangeClosed(1, n).filter(i -> a[i] > 0).count()
                && IntStream.rangeClosed(1, n).allMatch(i -> (u[a[i]] = true))
                && IntStream.rangeClosed(1, n).filter(i -> !u[i]).toArray() instanceof int[] fr && new int[1] instanceof int[] p
                ? IntStream.rangeClosed(1, n).mapToObj(i -> a[i] > 0 ? a[i] : fr[p[0]++]).map(String::valueOf).collect(Collectors.joining(" ")) : "-1");
    }
}
