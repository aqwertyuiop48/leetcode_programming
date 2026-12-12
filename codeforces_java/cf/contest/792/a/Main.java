import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(new String(System.in.readAllBytes()).trim().split("\\s+") instanceof String[] t && (Integer) Integer.parseInt(t[0]) instanceof Integer n
                && IntStream.range(0, n).map(i -> Integer.parseInt(t[1 + i])).sorted().toArray() instanceof int[] a
                && (Integer) IntStream.range(1, n).map(i -> a[i] - a[i - 1]).min().getAsInt() instanceof Integer mn
                ? mn + " " + IntStream.range(1, n).filter(i -> a[i] - a[i - 1] == mn).count() : "");
    }
}
