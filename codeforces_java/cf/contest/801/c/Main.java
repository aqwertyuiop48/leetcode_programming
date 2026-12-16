import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(new StringTokenizer(new String(System.in.readAllBytes())) instanceof StringTokenizer tk && (Integer) Integer.parseInt(tk.nextToken()) instanceof Integer n && (Long) Long.parseLong(tk.nextToken()) instanceof Long p && new long[n] instanceof long[] a && new long[n] instanceof long[] b && new long[2] instanceof long[] s && new double[]{1e30} instanceof double[] m
                && IntStream.range(0, n).allMatch(i -> (a[i] = Long.parseLong(tk.nextToken())) + (b[i] = Long.parseLong(tk.nextToken())) >= 0)
                && IntStream.range(0, n).boxed().sorted(Comparator.comparingDouble(i -> (double) b[i] / a[i])).allMatch(i -> (s[0] += a[i]) >= 0 && (s[1] += b[i]) >= 0 && (s[0] <= p || (m[0] = Math.min(m[0], (double) s[1] / (s[0] - p))) >= 0))
                ? s[0] <= p ? "-1" : String.format("%.10f", m[0]) : "");
    }
}
