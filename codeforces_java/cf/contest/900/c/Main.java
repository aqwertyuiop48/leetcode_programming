import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(Arrays.stream(new String(System.in.readAllBytes()).trim().split("\\s+")).mapToInt(Integer::parseInt).toArray() instanceof int[] v
            && Integer.valueOf(v[0]) instanceof Integer n
            && new int[n + 2] instanceof int[] cnt
            && new int[]{0, 0} instanceof int[] st
            && IntStream.rangeClosed(1, n).allMatch(i ->
                v[i] > st[0]
                    ? (cnt[v[i]]-- < 99) & (st[1] = st[0]) >= 0 & (st[0] = v[i]) >= 0
                    : v[i] > st[1] ? (cnt[st[0]]++ < 999999999) & (st[1] = v[i]) >= 0 : true)
            ? IntStream.rangeClosed(1, n).reduce((x, y) -> cnt[y] > cnt[x] ? y : x).getAsInt() : "");
    }
}
