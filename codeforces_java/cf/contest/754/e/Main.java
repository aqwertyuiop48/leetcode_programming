import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(new String(System.in.readAllBytes()).trim().split("\\s+") instanceof String[] t && (Integer) Integer.parseInt(t[0]) instanceof Integer n && (Integer) Integer.parseInt(t[1]) instanceof Integer m
                && (Integer) Integer.parseInt(t[2 + n]) instanceof Integer r && (Integer) Integer.parseInt(t[3 + n]) instanceof Integer c && (Integer) 7 instanceof Integer W
                && new long[26][n][2 * W + 2] instanceof long[][][] D && IntStream.range(0, n * 2 * m).allMatch(z -> (D[t[2 + z / (2 * m)].charAt(z % (2 * m) % m) - 97][z / (2 * m)][z % (2 * m) >> 6] |= 1L << (z % (2 * m))) != 0)
                && new long[n][W] instanceof long[][] res && IntStream.range(0, n * W).allMatch(z -> (res[z / W][z % W] = -1L) != 0)
                && IntStream.range(0, r * c).filter(pc -> t[4 + n + pc / c].charAt(pc % c) != '?').allMatch(pc -> D[t[4 + n + pc / c].charAt(pc % c) - 97] instanceof long[][] Dc && (Integer) (pc / c) instanceof Integer x
                        && (Integer) (pc % c % m) instanceof Integer y && (Integer) (y >> 6) instanceof Integer a && (Integer) (y & 63) instanceof Integer s
                        && (Integer) (x % n) instanceof Integer xm && IntStream.range(0, n).allMatch(i -> res[i] instanceof long[] R && Dc[i + xm >= n ? i + xm - n : i + xm] instanceof long[] Dr && (R[0] &= (Dr[a + 0] >>> s) | (Dr[a + 1] << 1 << (63 - s))) + (R[1] &= (Dr[a + 1] >>> s) | (Dr[a + 2] << 1 << (63 - s))) + (R[2] &= (Dr[a + 2] >>> s) | (Dr[a + 3] << 1 << (63 - s))) + (R[3] &= (Dr[a + 3] >>> s) | (Dr[a + 4] << 1 << (63 - s))) + (R[4] &= (Dr[a + 4] >>> s) | (Dr[a + 5] << 1 << (63 - s))) + (R[5] &= (Dr[a + 5] >>> s) | (Dr[a + 6] << 1 << (63 - s))) + (R[6] &= (Dr[a + 6] >>> s) | (Dr[a + 7] << 1 << (63 - s))) != 7 || true))
                ? Arrays.stream(res).map(row -> IntStream.range(0, m).mapToObj(j -> (row[j >> 6] >>> (j & 63) & 1) == 1 ? "1" : "0").collect(Collectors.joining())).collect(Collectors.joining("\n")) : "");
    }
}
