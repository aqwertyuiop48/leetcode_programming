import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(Arrays.stream(new String(System.in.readAllBytes()).trim().split("\\s+")).mapToInt(Integer::parseInt).toArray() instanceof int[] v
            && Integer.valueOf(Math.min((v[3] % 12) * 3600, (v[4] % 12) * 3600)) instanceof Integer lo
            && Integer.valueOf(Math.max((v[3] % 12) * 3600, (v[4] % 12) * 3600)) instanceof Integer hi
            && new int[]{(v[0] % 12) * 3600 + v[1] * 60 + v[2], (v[1] * 60 + v[2]) * 12 % 43200, v[2] * 720} instanceof int[] h
            ? (Arrays.stream(h).allMatch(x -> x > lo && x < hi) || Arrays.stream(h).noneMatch(x -> x > lo && x < hi) ? "YES" : "NO")
            : "");
    }
}
