import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(new String(System.in.readAllBytes()).trim().split("\\s+") instanceof String[] t && (Integer) Integer.parseInt(t[0]) instanceof Integer n && t[1] instanceof String s && new int[128] instanceof int[] cnt
                && IntStream.range(0, n).allMatch(i -> ++cnt[s.charAt(i)] > 0)
                && (Integer) (int) IntStream.range(0, 128).filter(c -> cnt[c] % 2 == 1).count() instanceof Integer o
                && (Integer) IntStream.rangeClosed(1, n).filter(k -> n % k == 0 && ((n / k) % 2 == 0 ? o == 0 : k >= o)).findFirst().getAsInt() instanceof Integer k && (Integer) (n / k) instanceof Integer len
                && IntStream.range(0, 128).mapToObj(c -> String.valueOf((char) c).repeat(cnt[c] / 2)).collect(Collectors.joining()) instanceof String P
                && (Integer) ((k - o) / 2) instanceof Integer e && (Integer) (len / 2) instanceof Integer h
                && IntStream.range(0, 128).filter(c -> cnt[c] % 2 == 1).mapToObj(c -> String.valueOf((char) c)).collect(Collectors.joining()) + P.substring(P.length() - e).chars().mapToObj(c -> "" + (char) c + (char) c).collect(Collectors.joining()) instanceof String centers
                && P.substring(0, P.length() - e) instanceof String pp
                ? k + "\n" + IntStream.range(0, k).mapToObj(i -> pp.substring(i * h, (i + 1) * h) + (len % 2 == 1 ? String.valueOf(centers.charAt(i)) : "") + new StringBuilder(pp.substring(i * h, (i + 1) * h)).reverse()).collect(Collectors.joining(" ")) : "");
    }
}
