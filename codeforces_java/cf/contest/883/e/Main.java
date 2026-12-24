import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(new String(System.in.readAllBytes()).trim().split("\\s+") instanceof String[] t && (Integer) Integer.parseInt(t[0]) instanceof Integer n && t[1] instanceof String pat && (Integer) Integer.parseInt(t[2]) instanceof Integer m
                && Arrays.stream(t, 3, 3 + m).filter(w -> IntStream.range(0, n).allMatch(i -> pat.charAt(i) == '*' ? pat.indexOf(w.charAt(i)) < 0 : w.charAt(i) == pat.charAt(i))).toArray(String[]::new) instanceof String[] cand
                ? IntStream.range(0, 26).filter(c -> pat.indexOf('a' + c) < 0 && Arrays.stream(cand).allMatch(w -> w.indexOf('a' + c) >= 0)).count() : "");
    }
}
