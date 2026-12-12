import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(new String(System.in.readAllBytes()).trim() instanceof String e && new int[1] instanceof int[] st
                && Arrays.stream(e.split("(?=[+-])")).allMatch(p -> (st[0] += (p.startsWith("-") ? -1 : 1) * Integer.parseInt(p.startsWith("+") || p.startsWith("-") ? p.substring(1) : p)) != Integer.MIN_VALUE)
                ? String.valueOf(st[0]).chars().mapToObj(c -> ">" + "+".repeat(c) + ".").collect(Collectors.joining("\n")) : "");
    }
}
