


import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(
            System.in.readAllBytes() instanceof byte[] raw
            && new int[raw.length / 2 + 8] instanceof int[] tk
            && new int[3] instanceof int[] ps
            && IntStream.rangeClosed(0, raw.length).allMatch(i ->
                i < raw.length && raw[i] >= '0' && raw[i] <= '9'
                    ? (ps[0] = ps[0] * 10 + raw[i] - '0') >= 0 && (ps[2] = 1) > 0
                    : (ps[2] != 1 || ((tk[ps[1]++] = ps[0]) >= 0 && (ps[0] = 0) == 0)) && (ps[2] = 0) == 0)
            && Long.valueOf(tk[0]) instanceof Long n
            && Integer.valueOf(tk[1]) instanceof Integer m
            && new long[tk[0] + 1] instanceof long[] deg
            && IntStream.range(0, 2 * m).allMatch(i -> ++deg[tk[2 + i]] > 0)
            ? n * (n - 1) * (n - 2) / 6 - Arrays.stream(deg).map(d -> d * (n - 1 - d)).sum() / 2 : "");
    }
}
