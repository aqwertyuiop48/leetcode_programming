import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(new StringTokenizer(new String(System.in.readAllBytes())) instanceof StringTokenizer tk && (Integer) Integer.parseInt(tk.nextToken()) instanceof Integer n && (Integer) Integer.parseInt(tk.nextToken()) instanceof Integer k
                && new long[n] instanceof long[] a && new long[n] instanceof long[] b && new PriorityQueue<Long>() instanceof PriorityQueue<Long> q && new long[2] instanceof long[] pc
                && IntStream.range(0, n).allMatch(i -> (a[i] = 2 * Long.parseLong(tk.nextToken())) >= 0) && IntStream.range(0, n).allMatch(i -> (b[i] = 2 * Long.parseLong(tk.nextToken())) >= 0)
                && ((LongUnaryOperator) lam -> (q.removeIf(x -> true) || true) && (pc[0] = 0) == 0 && (pc[1] = 0) == 0
                        && IntStream.range(0, n).allMatch(i -> (q.isEmpty() || a[i] <= (q.peek() >> 1) ? a[i] < lam - b[i] && ++pc[0] > 0 && (pc[1] += lam - b[i] - a[i]) > Long.MIN_VALUE && q.add(2 * (lam - b[i]) + 1) || q.add(2 * a[i])
                                : (q.peek() >> 1) < lam - b[i] && ((q.peek() & 1) == 1 || ++pc[0] > 0) && (pc[1] += lam - b[i] - (q.peek() >> 1)) > Long.MIN_VALUE && q.poll() != null && q.add(2 * a[i]) && q.add(2 * (lam - b[i]) + 1) || q.add(2 * a[i]))) ? pc[0] : -1) instanceof LongUnaryOperator pass
                && new long[]{0, 2000000005L} instanceof long[] lh
                && IntStream.range(0, 33).allMatch(z -> lh[0] >= lh[1] || (pass.applyAsLong(2 * ((lh[0] + lh[1] + 1) / 2) - 1) <= k ? (lh[0] = (lh[0] + lh[1] + 1) / 2) >= 0 : (lh[1] = (lh[0] + lh[1] + 1) / 2 - 1) >= 0))
                && pass.applyAsLong(2 * lh[0] - 1) >= 0
                ? lh[0] * k - (pc[1] + pc[0]) / 2 : "");
    }
}
