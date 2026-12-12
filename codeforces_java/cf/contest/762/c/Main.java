import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.println(new Scanner(System.in) instanceof Scanner sc && sc.next() instanceof String a && sc.next() instanceof String b && (Integer) a.length() instanceof Integer n && (Integer) b.length() instanceof Integer m
                && new int[m + 1] instanceof int[] pre && new int[m + 1] instanceof int[] suf && (suf[m] = n) >= 0
                && IntStream.range(0, m).allMatch(i -> (pre[i + 1] = pre[i] > n - 1 ? n + 1 : a.indexOf(b.charAt(i), pre[i]) < 0 ? n + 1 : a.indexOf(b.charAt(i), pre[i]) + 1) >= 0)
                && IntStream.iterate(m - 1, j -> j >= 0, j -> j - 1).allMatch(j -> (suf[j] = suf[j + 1] <= 0 ? -1 : a.lastIndexOf(b.charAt(j), suf[j + 1] - 1)) >= -1)
                && new int[]{-1, 0, 0} instanceof int[] best && new int[]{0} instanceof int[] jp
                && IntStream.rangeClosed(0, m).filter(i -> pre[i] <= n).allMatch(i -> Stream.iterate(0, z -> jp[0] < i || jp[0] < m && suf[jp[0]] < pre[i], z -> jp[0]++).count() >= 0
                        && (i + m - jp[0] <= best[0] || (best[0] = i + m - jp[0]) + (best[1] = i) + (best[2] = jp[0]) > 0))
                && (b.substring(0, best[1]) + b.substring(best[2])) instanceof String r
                ? r.isEmpty() ? "-" : r : "");
    }
}
