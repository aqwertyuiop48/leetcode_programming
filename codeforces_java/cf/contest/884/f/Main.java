import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new String(raw).trim().split("\\s+") instanceof String[] tk && (Integer) Integer.parseInt(tk[0]) instanceof Integer n && tk[1] instanceof String s
                && IntStream.range(0, n).map(i -> Integer.parseInt(tk[2 + i])).toArray() instanceof int[] b && new int[26] instanceof int[] cnt
                && IntStream.range(0, n / 2).filter(i -> s.charAt(i) == s.charAt(n - 1 - i)).map(i -> cnt[s.charAt(i) - 97]++).sum() >= 0
                && (Integer) Arrays.stream(cnt).sum() instanceof Integer K && (Integer) Arrays.stream(cnt).max().getAsInt() instanceof Integer mx
                && (Integer) IntStream.range(0, 26).filter(c -> cnt[c] == mx).findFirst().getAsInt() instanceof Integer c
                ? (Object) (Arrays.stream(b).sum() - IntStream.range(0, n / 2).filter(i -> s.charAt(i) == s.charAt(n - 1 - i)).map(i -> Math.min(b[i], b[n - 1 - i])).sum()
                        - IntStream.range(0, n / 2).filter(i -> s.charAt(i) != s.charAt(n - 1 - i) && s.charAt(i) - 97 != c && s.charAt(n - 1 - i) - 97 != c).map(i -> Math.min(b[i], b[n - 1 - i])).sorted().limit(Math.max(0, 2 * mx - K)).sum()) : "");
    }
}
