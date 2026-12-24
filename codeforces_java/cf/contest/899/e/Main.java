import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(Arrays.stream(new String(System.in.readAllBytes()).trim().split("\\s+")).mapToInt(Integer::parseInt).toArray() instanceof int[] v
            && Integer.valueOf(v[0]) instanceof Integer n
            && IntStream.range(0, n).filter(i -> i == 0 || v[i + 1] != v[i]).toArray() instanceof int[] st
            && Integer.valueOf(st.length) instanceof Integer m
            && IntStream.range(0, m + 2).map(j -> j == 0 || j == m + 1 ? 0 : (j < m ? st[j] : n) - st[j - 1]).toArray() instanceof int[] len
            && IntStream.range(0, m + 2).map(j -> j == 0 ? -1 : j == m + 1 ? -2 : v[st[j - 1] + 1]).toArray() instanceof int[] val
            && IntStream.range(0, m + 2).map(j -> j - 1).toArray() instanceof int[] prev
            && IntStream.range(0, m + 2).map(j -> j + 1).toArray() instanceof int[] next
            && new int[]{0} instanceof int[] ops
            && new PriorityQueue<Long>() instanceof PriorityQueue<Long> pq
            && IntStream.rangeClosed(1, m).allMatch(j -> pq.add(((long) (n - len[j]) << 20) | j))
            && (IntStream.range(0, 2 * m + 2).allMatch(z -> pq.isEmpty() ? false
                : pq.poll() instanceof Long key
                && Integer.valueOf((int) (key & 1048575)) instanceof Integer i
                && n - (key >> 20) - len[i] == 0 && len[i] > 0
                && Integer.valueOf(prev[i]) instanceof Integer pr
                && Integer.valueOf(next[i]) instanceof Integer nx
                ? (len[i] = 0) == 0
                    & (next[pr] = nx) >= 0
                    & (prev[nx] = pr) >= 0
                    & ops[0]++ >= 0
                    & (val[pr] == val[nx]
                        ? (len[pr] += len[nx]) > 0
                            & (len[nx] = 0) == 0
                            & (next[pr] = next[nx]) >= 0
                            & (prev[next[nx]] = pr) >= 0
                            & pq.add(((long) (n - len[pr]) << 20) | pr)
                        : true)
                : true) || true)
            ? ops[0] : "");
    }
}
