import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(new String(System.in.readAllBytes()).trim().split("\\s+") instanceof String[] t
            && Integer.valueOf(t[1]) instanceof Integer n
            ? (Arrays.stream(t, 2, 2 + n).anyMatch(w -> w.equals(t[0]))
                || (Arrays.stream(t, 2, 2 + n).anyMatch(w -> w.charAt(1) == t[0].charAt(0))
                    && Arrays.stream(t, 2, 2 + n).anyMatch(w -> w.charAt(0) == t[0].charAt(1))) ? "YES" : "NO")
            : "");
    }
}
