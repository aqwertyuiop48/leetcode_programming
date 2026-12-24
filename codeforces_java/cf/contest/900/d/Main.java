import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.print(new Scanner(System.in) instanceof Scanner s
            && Long.valueOf(s.nextLong()) instanceof Long x
            && Long.valueOf(s.nextLong()) instanceof Long y
            && Integer.valueOf(y % x == 0 ? Math.toIntExact(y / x) : 0) instanceof Integer q
            && new int[]{q} instanceof int[] rem
            && IntStream.rangeClosed(2, 31623).filter(p -> q > 1 && rem[0] % p == 0 && !IntStream.range(0, 31).allMatch(z -> rem[0] % p == 0 && (rem[0] /= p) > 0)).toArray() instanceof int[] ps
            && IntStream.concat(Arrays.stream(ps), IntStream.of(rem[0]).filter(r -> r > 1)).toArray() instanceof int[] pr
            && new long[31] instanceof long[] sq
            && (sq[0] = 2) > 0
            && IntStream.range(0, 30).allMatch(j -> (sq[j + 1] = sq[j] * sq[j] % 1000000007L) > 0)
            ? q == 0 ? 0 : (IntStream.range(0, 1 << pr.length).mapToLong(mask ->
                Integer.valueOf(IntStream.range(0, pr.length).filter(b -> (mask >> b & 1) == 1).map(b -> pr[b]).reduce(1, (u, w) -> u * w)) instanceof Integer d
                ? (Integer.bitCount(mask) % 2 == 0 ? 1 : -1) * IntStream.range(0, 30).filter(j -> (q / d - 1 >> j & 1) == 1).mapToLong(j -> sq[j]).reduce(1L, (u, w) -> u * w % 1000000007L)
                : 0L).sum() % 1000000007L + 1000000007L) % 1000000007L
            : "");
    }
}
