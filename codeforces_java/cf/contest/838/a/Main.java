import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.println(new Scanner(System.in) instanceof Scanner sc && (Integer) sc.nextInt() instanceof Integer n && (Integer) sc.nextInt() instanceof Integer m
                && new int[(n + 1) * (m + 1)] instanceof int[] pre
                && IntStream.range(0, n).allMatch(i -> sc.next() instanceof String row && IntStream.range(0, m).allMatch(j -> (pre[(i + 1) * (m + 1) + j + 1] = row.charAt(j) - 48 + pre[i * (m + 1) + j + 1] + pre[(i + 1) * (m + 1) + j] - pre[i * (m + 1) + j]) >= 0))
                ? IntStream.rangeClosed(2, Math.max(n, m)).mapToLong(k -> IntStream.range(0, (n + k - 1) / k).mapToLong(bi -> IntStream.range(0, (m + k - 1) / k).mapToLong(bj ->
                Math.min(pre[Math.min(n, bi * k + k) * (m + 1) + Math.min(m, bj * k + k)] - pre[bi * k * (m + 1) + Math.min(m, bj * k + k)] - pre[Math.min(n, bi * k + k) * (m + 1) + bj * k] + pre[bi * k * (m + 1) + bj * k],
                        k * k - (pre[Math.min(n, bi * k + k) * (m + 1) + Math.min(m, bj * k + k)] - pre[bi * k * (m + 1) + Math.min(m, bj * k + k)] - pre[Math.min(n, bi * k + k) * (m + 1) + bj * k] + pre[bi * k * (m + 1) + bj * k]))).sum()).sum()).min().getAsLong() : "");
    }
}
