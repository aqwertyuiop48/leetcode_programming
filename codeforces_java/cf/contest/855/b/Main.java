import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(System.in.readAllBytes() instanceof byte[] raw && new long[raw.length / 2 + 2] instanceof long[] o && new long[4] instanceof long[] st
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((st[1] = st[1] * 10 + x - 48) | (st[2] = 1)) < 0 : x == 45 ? (st[3] = 1) < 0 : st[2] == 1 && ((o[(int) st[0]++] = st[3] == 1 ? -st[1] : st[1]) | (st[1] = 0) | (st[2] = 0) | (st[3] = 0)) < 0).count() >= 0
                && new long[]{Long.MIN_VALUE / 2, Long.MIN_VALUE / 2, Long.MIN_VALUE / 2} instanceof long[] b
                && IntStream.range(0, (int) o[0]).filter(i -> ((b[0] = Math.max(b[0], o[1] * o[4 + i])) | (b[1] = Math.max(b[1], b[0] + o[2] * o[4 + i])) | (b[2] = Math.max(b[2], b[1] + o[3] * o[4 + i])) | 1) == 0).count() == 0
                ? b[2] : "");
    }
}
