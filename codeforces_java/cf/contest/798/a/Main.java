import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(new String(System.in.readAllBytes()).trim() instanceof String s
                && (Integer) (int) IntStream.range(0, s.length() / 2).filter(i -> s.charAt(i) != s.charAt(s.length() - 1 - i)).count() instanceof Integer c
                ? (c == 1 || (c == 0 && s.length() % 2 == 1) ? "YES" : "NO") : "");
    }
}
