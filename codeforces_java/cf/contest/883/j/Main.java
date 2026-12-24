import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : ps[2] == 1 && ((o[ps[0]++] = ps[1]) | (ps[1] = 0) | (ps[2] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && (Integer) o[1] instanceof Integer m && new long[n] instanceof long[] A && new int[n + 1] instanceof int[] suf && new int[n] instanceof int[] head && new int[m] instanceof int[] nxt && new long[2] instanceof long[] st
                && IntStream.range(0, n).allMatch(i -> (A[i] = (i > 0 ? A[i - 1] : 0) + o[2 + i]) > 0 && (head[i] = -1) < 0)
                && IntStream.range(0, n).allMatch(z -> (suf[n - 1 - z] = Math.max(suf[n - z], o[2 + n - 1 - z])) > 0)
                && IntStream.range(0, m).allMatch(j -> new int[]{0, n} instanceof int[] lh && IntStream.range(0, 18).allMatch(z -> lh[0] >= lh[1] || ((lh[0] + lh[1]) >>> 1) >= 0 && (suf[(lh[0] + lh[1]) >>> 1] >= o[2 + n + j] ? (lh[0] = ((lh[0] + lh[1]) >>> 1) + 1) > 0 : (lh[1] = (lh[0] + lh[1]) >>> 1) >= 0))
                        && (lh[0] == 0 || (nxt[j] = head[lh[0] - 1]) >= -1 && (head[lh[0] - 1] = j) >= 0))
                && new PriorityQueue<Long>(Collections.reverseOrder()) instanceof PriorityQueue<Long> pq
                && IntStream.range(0, n).allMatch(i -> IntStream.iterate(head[i], j -> j >= 0, j -> nxt[j]).allMatch(j -> pq.add((long) o[2 + n + m + j]) && (st[0] += o[2 + n + m + j]) > 0)
                        && (IntStream.range(0, m + 1).anyMatch(z -> !(st[0] > A[i] && !pq.isEmpty() && (st[0] -= pq.poll()) >= Long.MIN_VALUE)) || true))
                ? pq.size() : "");
    }
}
