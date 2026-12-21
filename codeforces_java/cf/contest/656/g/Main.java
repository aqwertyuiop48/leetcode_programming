
import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(new String(System.in.readAllBytes()).trim().split("\\s+", 4) instanceof String[] p && p.length >= 4 && (Integer) Integer.parseInt(p[1]) instanceof Integer n && (Integer) Integer.parseInt(p[2]) instanceof Integer t
                && new int[n] instanceof int[] b && new int[1] instanceof int[] c
                && p[3].chars().filter(ch -> (ch | 32) == 'y' || (ch | 32) == 'n').allMatch(ch -> (b[c[0]++ % n] += (ch | 32) == 'y' ? 1 : 0) >= 0)
                        ? IntStream.of(b).filter(x -> x >= t).count() : 0);
    }
}
