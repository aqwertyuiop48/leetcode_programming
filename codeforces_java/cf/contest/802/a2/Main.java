import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(new StringTokenizer(new String(System.in.readAllBytes())) instanceof StringTokenizer tk && (Integer) Integer.parseInt(tk.nextToken()) instanceof Integer n && (Integer) Integer.parseInt(tk.nextToken()) instanceof Integer k
                && new int[n] instanceof int[] a && new int[n] instanceof int[] nx && new int[n + 1] instanceof int[] last && new boolean[n + 1] instanceof boolean[] inC && new long[1] instanceof long[] cost && new TreeSet<Integer>() instanceof TreeSet<Integer> ts
                && IntStream.range(0, n).allMatch(i -> (a[i] = Integer.parseInt(tk.nextToken())) >= 0)
                && IntStream.range(0, n + 1).allMatch(i -> (last[i] = n) >= 0)
                && IntStream.range(0, n).allMatch(t -> (nx[n - 1 - t] = last[a[n - 1 - t]]) >= 0 && (last[a[n - 1 - t]] = n - 1 - t) >= 0)
                && IntStream.range(0, n).allMatch(i -> (inC[a[i]] ? ts.remove(i) : cost[0]++ >= 0 && (ts.size() < k || !(inC[a[ts.pollLast() % n]] = false))) && ts.add(nx[i] < n ? nx[i] : n + i) && (inC[a[i]] = true))
                ? cost[0] : "");
    }
}
