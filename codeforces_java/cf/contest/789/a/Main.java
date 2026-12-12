import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(new String(System.in.readAllBytes()).trim().split("\\s+") instanceof String[] t && (Integer) Integer.parseInt(t[0]) instanceof Integer n && (Long) Long.parseLong(t[1]) instanceof Long k
                ? (IntStream.range(0, n).mapToLong(i -> (Long.parseLong(t[2 + i]) + k - 1) / k).sum() + 1) / 2 : "");
    }
}
