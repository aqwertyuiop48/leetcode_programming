import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.println(new Scanner(System.in) instanceof Scanner sc && (Long) sc.nextLong() instanceof Long t && (Integer) sc.nextInt() instanceof Integer l && (Integer) sc.nextInt() instanceof Integer r
                && (Long) 1000000007L instanceof Long M && new int[r + 1] instanceof int[] spf && new int[r + 1] instanceof int[] f
                && IntStream.rangeClosed(2, (int) Math.sqrt(r) + 1).filter(i -> (long) i * i <= r && spf[i] == 0)
                        .allMatch(i -> IntStream.range(0, (r - i * i) / i + 1).map(k -> i * i + k * i).filter(j -> spf[j] == 0).allMatch(j -> (spf[j] = i) > 0) || true)
                && new long[]{1, 0} instanceof long[] st
                && IntStream.rangeClosed(2, r).allMatch(n -> (Integer) (spf[n] == 0 ? n : spf[n]) instanceof Integer p
                        && (f[n] = (int) (((long) (n / p) * ((long) p * (p - 1) / 2) + f[n / p]) % M)) >= 0
                        && (n < l || (st[1] = (st[1] + st[0] * f[n]) % M) >= 0) && (n < l || (st[0] = st[0] * t % M) >= 0))
                ? st[1] : "");
    }
}
