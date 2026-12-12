import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(new String(System.in.readAllBytes()).trim().split("\\s+") instanceof String[] t && (Integer) Integer.parseInt(t[0]) instanceof Integer n
                && (Integer) Integer.parseInt(t[1]) instanceof Integer m && (Integer) Integer.parseInt(t[2]) instanceof Integer k
                ? IntStream.range(0, n).filter(i -> Integer.parseInt(t[3 + i]) > 0 && Integer.parseInt(t[3 + i]) <= k).map(i -> Math.abs(i + 1 - m) * 10).min().getAsInt() : "");
    }
}
