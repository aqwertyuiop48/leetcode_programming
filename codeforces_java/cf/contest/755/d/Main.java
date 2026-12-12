import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.println(new Scanner(System.in) instanceof Scanner sc && (Integer) sc.nextInt() instanceof Integer n && (Integer) sc.nextInt() instanceof Integer k0 && (Integer) Math.min(k0, n - k0) instanceof Integer k
                && new long[n + 1] instanceof long[] bit && new long[]{1, 0} instanceof long[] st
                ? IntStream.range(0, n).mapToObj(i -> (Integer) (int) st[1] instanceof Integer x && (Integer) ((x + k) % n) instanceof Integer y
                        && (Long) (x < y ? LongStream.of(0).map(z -> Stream.iterate(y, j -> j > 0, j -> j & (j - 1)).mapToLong(j -> bit[j]).sum() - Stream.iterate(x + 1, j -> j > 0, j -> j & (j - 1)).mapToLong(j -> bit[j]).sum()).sum()
                            : Stream.iterate(n, j -> j > 0, j -> j & (j - 1)).mapToLong(j -> bit[j]).sum() - Stream.iterate(x + 1, j -> j > 0, j -> j & (j - 1)).mapToLong(j -> bit[j]).sum() + Stream.iterate(y, j -> j > 0, j -> j & (j - 1)).mapToLong(j -> bit[j]).sum()) instanceof Long cr
                        && Stream.iterate(x + 1, j -> j <= n, j -> j + (j & -j)).allMatch(j -> ++bit[j] > 0) && Stream.iterate(y + 1, j -> j <= n, j -> j + (j & -j)).allMatch(j -> ++bit[j] > 0)
                        && (st[1] = y) >= 0 ? String.valueOf(st[0] += cr + 1) : "").collect(Collectors.joining(" ")) : "");
    }
}
