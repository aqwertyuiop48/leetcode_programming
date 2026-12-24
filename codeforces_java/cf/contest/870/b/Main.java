import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(Arrays.stream(new String(System.in.readAllBytes()).trim().split("\\s+")).mapToInt(Integer::parseInt).toArray() instanceof int[] v
            ? String.valueOf(v[1] == 1 ? Arrays.stream(v, 2, 2 + v[0]).min().getAsInt()
                : v[1] == 2 ? Math.max(v[2], v[1 + v[0]]) : Arrays.stream(v, 2, 2 + v[0]).max().getAsInt())
            : "");
    }
}
