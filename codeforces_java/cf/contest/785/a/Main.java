import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(new String(System.in.readAllBytes()).trim().split("\\s+") instanceof String[] t
                ? IntStream.range(1, t.length).map(i -> t[i].charAt(0) == 'T' ? 4 : t[i].charAt(0) == 'C' ? 6 : t[i].charAt(0) == 'O' ? 8 : t[i].charAt(0) == 'D' ? 12 : 20).sum() : "");
    }
}
