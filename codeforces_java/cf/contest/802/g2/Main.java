
import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.println((Integer) new Scanner(System.in).nextInt() instanceof Integer n && new long[]{n} instanceof long[] rem && new int[202] instanceof int[] cnt
                && IntStream.range(0, 200).allMatch(i -> rem[0] == 0 || (Integer) IntStream.rangeClosed(4, 200).filter(q -> (long) q * (q - 1) * (q - 2) * (q - 3) / 24 <= rem[0]).max().getAsInt() instanceof Integer m
                        && ++cnt[m] > 0 && (rem[0] -= (long) m * (m - 1) * (m - 2) * (m - 3) / 24) >= 0)
                && (Integer) IntStream.rangeClosed(0, 200).filter(j -> cnt[j] > 0).max().getAsInt() instanceof Integer M
                ? IntStream.rangeClosed(0, M).mapToObj(j -> "b".repeat(cnt[j]) + (j < M ? "a" : "")).collect(Collectors.joining()) + " aaaab" : "");
    }
}
