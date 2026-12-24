import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(Arrays.stream(new String(System.in.readAllBytes()).trim().split("\\s+")).skip(1).mapToInt(Integer::parseInt).toArray() instanceof int[] v
            && Long.valueOf(Arrays.stream(v).filter(x -> x == 1).count()) instanceof Long o
            && Long.valueOf(v.length - o) instanceof Long t
            ? Math.min(o, t) + Math.max(0, o - t) / 3 : "");
    }
}
