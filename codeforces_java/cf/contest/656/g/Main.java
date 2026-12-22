import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(new String(System.in.readAllBytes()).replaceAll("[^0-9A-Za-z]+", " ").trim().split(" ") instanceof String[] p
                && new int[4096] instanceof int[] cnt && (Integer) Integer.parseInt(p.length > 2 && p[2].matches("[0-9]+") ? p[2] : "1") instanceof Integer t
                && Arrays.stream(p).skip(3).allMatch(r -> IntStream.range(0, Math.min(r.length(), 4096)).allMatch(j -> (cnt[j] += (r.charAt(j) | 32) == 'y' ? 1 : 0) >= 0))
                ? IntStream.of(cnt).filter(x -> x > 0 && x >= t).count() : 0);
    }
}
