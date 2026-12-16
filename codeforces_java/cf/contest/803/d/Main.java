import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(new String(System.in.readAllBytes()).split("\n") instanceof String[] ls && (Integer) Integer.parseInt(ls[0].trim()) instanceof Integer k
                && ls[1].stripTrailing().toCharArray() instanceof char[] t && (Integer) t.length instanceof Integer len
                && new int[len + 1] instanceof int[] pl && new int[4] instanceof int[] st
                && IntStream.range(0, len).allMatch(i -> ++st[1] > 0 && (t[i] != ' ' && t[i] != '-' && i != len - 1 || (pl[st[0]++] = st[1]) > 0 && (st[1] = 0) == 0))
                && (Integer) st[0] instanceof Integer m
                && new int[]{Arrays.stream(pl, 0, m).max().getAsInt(), Arrays.stream(pl, 0, m).sum()} instanceof int[] bs
                && ((IntPredicate) (w -> (st[2] = 1) == 1 && (st[3] = 0) == 0
                        && IntStream.range(0, m).allMatch(i -> st[3] + pl[i] <= w ? (st[3] += pl[i]) > 0 : (st[3] = pl[i]) > 0 && ++st[2] > 0)
                        && st[2] <= k)) instanceof IntPredicate ok
                && IntStream.range(0, 24).allMatch(z -> bs[0] >= bs[1] || (ok.test((bs[0] + bs[1]) / 2) ? (bs[1] = (bs[0] + bs[1]) / 2) >= 0 : (bs[0] = (bs[0] + bs[1]) / 2 + 1) >= 0))
                ? bs[0] + "\n" : "");
    }
}
