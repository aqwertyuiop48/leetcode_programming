import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(Arrays.stream(new String(System.in.readAllBytes()).trim().split("\\s+")).mapToInt(Integer::parseInt).toArray() instanceof int[] t
                && new PriorityQueue<Integer>() instanceof PriorityQueue<Integer> pq && new long[]{0} instanceof long[] acc
                && IntStream.range(0, t[0]).filter(i -> (acc[0] += (pq.isEmpty() || pq.peek() >= t[i + 1] ? 0 : t[i + 1] - pq.poll() + (pq.add(t[i + 1]) ? 0 : 0)) + (pq.add(t[i + 1]) ? 0 : 0)) >= 0).count() >= 0
                ? acc[0] : "");
    }
}
