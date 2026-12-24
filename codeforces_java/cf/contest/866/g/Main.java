import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(new String(System.in.readAllBytes()).trim().split("\\s+") instanceof String[] tk
            && Integer.valueOf(tk[0]) instanceof Integer F
            && Integer.valueOf(tk[1]) instanceof Integer B
            && Long.valueOf(tk[2]) instanceof Long N
            && IntStream.range(0, F).mapToLong(i -> Long.parseLong(tk[3 + i])).toArray() instanceof long[] p
            && IntStream.range(0, B).map(i -> Integer.parseInt(tk[3 + F + i])).toArray() instanceof int[] c
            && Integer.valueOf(Arrays.stream(c).max().getAsInt()) instanceof Integer D
            && LongStream.range(0, D).map(i -> i == 0 ? 1 : 0).toArray() instanceof long[] id
            && LongStream.range(0, D).map(i -> i == 0 ? 1 : 0).toArray() instanceof long[] g
            && IntStream.range(1, D).filter(s -> (g[s] = IntStream.range(0, B).filter(i -> c[i] <= s).mapToLong(i -> g[s - c[i]]).sum() % 1000000007L) < 0).count() >= 0
            && LongStream.range(0, D).map(j -> IntStream.range(0, B).filter(i -> D - c[i] == j).count()).toArray() instanceof long[] S
            && ((Function<long[], BigInteger>) a -> ByteBuffer.wrap(new byte[9 * a.length]) instanceof ByteBuffer bb && IntStream.range(0, a.length).mapToLong(i -> bb.putLong(9 * a.length - 8 - 9 * i, a[i]).capacity()).sum() >= 0 ? new BigInteger(1, bb.array()) : null) instanceof Function<long[], BigInteger> pk
            && ((BiFunction<BigInteger[], Integer, long[]>) (xy, n) -> xy[0].multiply(xy[1]).add(BigInteger.ONE.shiftLeft(72 * (2 * D - 1))).toByteArray() instanceof byte[] ba && ByteBuffer.wrap(ba) instanceof ByteBuffer bb ? IntStream.range(0, n).mapToLong(i -> (Long.remainderUnsigned(bb.getLong(ba.length - 8 - 9 * i), 1000000007L) + ba[ba.length - 9 - 9 * i] * 582344008L) % 1000000007L).toArray() : null) instanceof BiFunction<BigInteger[], Integer, long[]> pm
            && pk.apply(g) instanceof BigInteger Gp
            && pk.apply(S) instanceof BigInteger Sp
            && ((BinaryOperator<long[]>) (u, v) -> D == 1 ? new long[]{u[0] * v[0] % 1000000007L} : pk.apply(u) instanceof BigInteger X && pm.apply(new BigInteger[]{X, u == v ? X : pk.apply(v)}, 2 * D - 1) instanceof long[] r && pm.apply(new BigInteger[]{pk.apply(LongStream.range(0, D - 1).map(i -> r[(int) (2 * D - 2 - i)]).toArray()), Gp}, D - 1) instanceof long[] qr && pm.apply(new BigInteger[]{pk.apply(LongStream.range(0, D - 1).map(i -> qr[(int) (D - 2 - i)]).toArray()), Sp}, D) instanceof long[] t ? LongStream.range(0, D).map(i -> (r[(int) i] + t[(int) i]) % 1000000007L).toArray() : null) instanceof BinaryOperator<long[]> mul
            && ((UnaryOperator<long[]>) u -> LongStream.range(0, D).map(i -> ((i == 0 ? 0 : u[(int) i - 1]) + u[D - 1] * S[(int) i]) % 1000000007L).toArray()) instanceof UnaryOperator<long[]> mulx
            && ((LongFunction<long[]>) e -> IntStream.range(0, 64 - Long.numberOfLeadingZeros(e)).boxed().reduce(id, (acc, b) -> ((e >> (63 - Long.numberOfLeadingZeros(e) - b)) & 1) == 1 ? mulx.apply(mul.apply(acc, acc)) : mul.apply(acc, acc), (x, y) -> x)) instanceof LongFunction<long[]> powx
            && Arrays.stream(p).mapToObj(powx).reduce((x, y) -> LongStream.range(0, D).map(i -> (x[(int) i] + y[(int) i]) % 1000000007L).toArray()).get() instanceof long[] A
            && IntStream.range(0, 64 - Long.numberOfLeadingZeros(N)).boxed().reduce(id, (acc, b) -> ((N >> (63 - Long.numberOfLeadingZeros(N) - b)) & 1) == 1 ? mul.apply(mul.apply(acc, acc), A) : mul.apply(acc, acc), (x, y) -> x) instanceof long[] Pn
            ? LongStream.range(0, D).map(k -> Pn[(int) k] * g[(int) k] % 1000000007L).sum() % 1000000007L : "");
    }
}
