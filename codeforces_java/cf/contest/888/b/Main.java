import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new String(raw).trim().split("\\s+") instanceof String[] tk
                && (Long) 0L instanceof Long z
                ? (Object) (2 * Math.min(tk[1].chars().filter(ch -> ch == 'L').count(), tk[1].chars().filter(ch -> ch == 'R').count())
                        + 2 * Math.min(tk[1].chars().filter(ch -> ch == 'U').count(), tk[1].chars().filter(ch -> ch == 'D').count())) : "");
    }
}
