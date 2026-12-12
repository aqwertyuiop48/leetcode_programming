import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(new String(System.in.readAllBytes()).trim().split("\\s+") instanceof String[] t && (Integer) Integer.parseInt(t[0]) instanceof Integer n && (Integer) Integer.parseInt(t[1 + 2 * n]) instanceof Integer m
                ? Math.max(0, Math.max(IntStream.range(0, m).map(i -> Integer.parseInt(t[2 + 2 * n + 2 * i])).max().getAsInt() - IntStream.range(0, n).map(i -> Integer.parseInt(t[2 + 2 * i])).min().getAsInt(),
                        IntStream.range(0, n).map(i -> Integer.parseInt(t[1 + 2 * i])).max().getAsInt() - IntStream.range(0, m).map(i -> Integer.parseInt(t[3 + 2 * n + 2 * i])).min().getAsInt())) : "");
    }
}
