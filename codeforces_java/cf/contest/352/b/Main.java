



import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(System.in.readAllBytes() instanceof byte[] raw
            && new long[raw.length / 2 + 4] instanceof long[] vals && new long[4] instanceof long[] pr
            && IntStream.rangeClosed(0, raw.length).allMatch(i -> (i < raw.length && raw[i] > 47 && raw[i] < 58)
                ? (pr[0] = pr[0] * 10 + raw[i] - 48) >= 0 && (pr[2] = 1) > 0
                : pr[2] == 0 || ((vals[(int) pr[1]++] = pr[0]) != Long.MAX_VALUE && (pr[0] = 0) == 0 && (pr[2] = 0) == 0))
            && Integer.valueOf((int) vals[0]) instanceof Integer n && new int[100002] instanceof int[] last && new int[100002] instanceof int[] d
            && IntStream.range(0, n).allMatch(i -> Integer.valueOf((int) vals[1 + i]) instanceof Integer v
                && (last[v] == 0 || (d[v] == 0 ? (d[v] = i + 1 - last[v]) > 0 : d[v] < 0 || d[v] == i + 1 - last[v] || (d[v] = -1) < 0))
                && (last[v] = i + 1) > 0)
            && IntStream.rangeClosed(1, 100000).filter(v -> last[v] > 0 && d[v] >= 0).mapToObj(v -> v + " " + d[v]).toArray(String[]::new) instanceof String[] r
            ? r.length + "\n" + String.join("\n", r) : "");
    }
}
