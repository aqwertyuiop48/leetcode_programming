import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw
                && (Integer) IntStream.range(0, raw.length).filter(i -> raw[i] == 10).findFirst().getAsInt() instanceof Integer nl
                && new String(raw, 0, nl).trim().split(" +") instanceof String[] hd
                && (Integer) Integer.parseInt(hd[0]) instanceof Integer n && (Integer) Integer.parseInt(hd[1]) instanceof Integer m && (Integer) (m / 4) instanceof Integer m4 && (Integer) ((m + 63) / 64) instanceof Integer W
                && new int[]{nl + 1, 0, 0, 0, 0, 0} instanceof int[] st && new long[3] instanceof long[] cu && new int[2] instanceof int[] bs && new int[2] instanceof int[] cn
                && new long[2][W + 2] instanceof long[][] X && new long[2][W + 2] instanceof long[][] S && new int[2][W + 2] instanceof int[][] PC
                && (Integer) (1 << 21) instanceof Integer CAP && new int[CAP] instanceof int[] par
                && new int[m / 2 + 4] instanceof int[] tr && new int[m / 2 + 4] instanceof int[] fj && new int[m / 2 + 4] instanceof int[] sv
                && java.nio.ByteBuffer.wrap(raw) instanceof java.nio.ByteBuffer bb
                && ((LongUnaryOperator) x -> ((x & 0x0F0F0F0F0F0F0F0FL) + ((x >>> 6) & 0x0101010101010101L) * 9)) instanceof LongUnaryOperator f1
                && ((LongUnaryOperator) x -> ((x | (x >>> 4)) & 0x00FF00FF00FF00FFL)) instanceof LongUnaryOperator f2
                && ((LongUnaryOperator) x -> ((x | (x >>> 8)) & 0x0000FFFF0000FFFFL)) instanceof LongUnaryOperator f3
                && ((LongUnaryOperator) x -> ((x | (x >>> 16)) & 0xFFFFFFFFL)) instanceof LongUnaryOperator f4
                && f1.andThen(f2).andThen(f3).andThen(f4) instanceof LongUnaryOperator sw
                && new IntUnaryOperator[1] instanceof IntUnaryOperator[] fd
                && ((fd[0] = x -> par[x] < 0 ? x : par[par[x]] < 0 ? par[x] : (par[x] = fd[0].applyAsInt(par[x]))) instanceof IntUnaryOperator)
                && ((IntBinaryOperator) (a, b) -> a == b ? 0 : par[a] <= par[b]
                        ? (par[a] += par[b]) * 0 + (par[b] = a) * 0 + 1
                        : (par[b] += par[a]) * 0 + (par[a] = b) * 0 + 1) instanceof IntBinaryOperator lk
                && ((IntBinaryOperator) (a, b) -> lk.applyAsInt(fd[0].applyAsInt(a), fd[0].applyAsInt(b))) instanceof IntBinaryOperator uni
                && IntStream.range(0, n).mapToLong(r -> (X[r & 1] instanceof long[] xc && X[(r & 1) ^ 1] instanceof long[] xp && S[r & 1] instanceof long[] sc && S[(r & 1) ^ 1] instanceof long[] sp
                        && PC[r & 1] instanceof int[] pcc && PC[(r & 1) ^ 1] instanceof int[] pcp && (Integer) cn[(r & 1) ^ 1] instanceof Integer pn)
                        ? (long) ((raw[st[0]] <= 32 ? st[0]++ : 0) + (raw[st[0]] <= 32 ? st[0]++ : 0) + (raw[st[0]] <= 32 ? st[0]++ : 0))
                        + IntStream.rangeClosed(1, W).mapToLong(i -> xc[i] = (m4 - (i - 1) * 16 >= 16
                                ? sw.applyAsLong(bb.getLong(st[0] + (i - 1) * 16)) << 32 | sw.applyAsLong(bb.getLong(st[0] + (i - 1) * 16 + 8))
                                : Long.parseUnsignedLong(new String(raw, st[0] + (i - 1) * 16, m4 - (i - 1) * 16), 16) << (4 * (16 - (m4 - (i - 1) * 16))))).sum() * 0
                        + (st[0] += m4) * 0 + (st[1] = 0)
                        + IntStream.rangeClosed(1, W).map(i -> (pcc[i] = st[1]) * 0 + (st[1] += Long.bitCount(sc[i] = xc[i] & ~((xc[i] >>> 1) | (xc[i - 1] << 63))))).sum() * 0
                        + (cn[r & 1] = st[1]) * 0 + (st[5] += st[1]) * 0
                        + (bs[(r & 1) ^ 1] + pn + st[1] > CAP
                                ? IntStream.range(0, pn).map(j -> tr[j] = fd[0].applyAsInt(bs[(r & 1) ^ 1] + j)).sum() * 0
                                + IntStream.range(0, pn).map(j -> (par[tr[j]] < 0 ? (sv[j] = par[tr[j]]) * 0 + (par[tr[j]] = (1 << 30) + j) * 0 : 0) + (fj[j] = par[tr[j]] - (1 << 30)) * 0).sum() * 0
                                + IntStream.range(0, pn).map(j -> par[j] = fj[j] == j ? sv[j] : fj[j]).sum() * 0
                                + (bs[(r & 1) ^ 1] = 0) * 0
                                : 0)
                        + (bs[r & 1] = bs[(r & 1) ^ 1] + pn) * 0
                        + IntStream.of(0).peek(z -> Arrays.fill(par, bs[r & 1], bs[r & 1] + cn[r & 1], -1)).sum() * 0
                        + (cu[1] = 0) + (cu[0] = 0)
                        + IntStream.range(0, W + IntStream.rangeClosed(1, W).map(i -> Long.bitCount((xp[i] & xc[i]) & ~(((xp[i] & xc[i]) >>> 1) | ((xp[i - 1] & xc[i - 1]) << 63)))).sum() + 1).map(z -> cu[0] != 0
                                ? (int) (cu[2] += uni.applyAsInt(bs[(r & 1) ^ 1] + pcp[(int) cu[1]] + Long.bitCount(sp[(int) cu[1]] >>> (63 - Long.numberOfLeadingZeros(cu[0]))) - 1,
                                        bs[r & 1] + pcc[(int) cu[1]] + Long.bitCount(sc[(int) cu[1]] >>> (63 - Long.numberOfLeadingZeros(cu[0]))) - 1)) * 0 + (int) ((cu[0] ^= Long.highestOneBit(cu[0])) & 0)
                                : (++cu[1] <= W ? (int) ((cu[0] = (xp[(int) cu[1]] & xc[(int) cu[1]]) & ~(((xp[(int) cu[1]] & xc[(int) cu[1]]) >>> 1) | ((xp[(int) cu[1] - 1] & xc[(int) cu[1] - 1]) << 63))) & 0) : 0)).sum() * 0
                        : 0L).sum() >= 0
                ? (Object) (st[5] - cu[2]) : "");
    }
}
