import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(new String(System.in.readAllBytes()).trim().split("\\s+") instanceof String[] t && (Integer) Integer.parseInt(t[0]) instanceof Integer n && (Integer) Integer.parseInt(t[1]) instanceof Integer k
                && IntStream.range(0, n).map(i -> Integer.parseInt(t[2 + i]) - Integer.parseInt(t[2 + n + i])).sorted().toArray() instanceof int[] df
                ? IntStream.range(0, n).mapToLong(i -> Long.parseLong(t[2 + n + i])).sum() + IntStream.range(0, n).filter(i -> i < k || df[i] < 0).mapToLong(i -> df[i]).sum() : "");
    }
}
