import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(Arrays.stream(new String(System.in.readAllBytes()).trim().split("\\s+")).skip(1).map(Integer::valueOf).toList() instanceof List<Integer> v
            && IntStream.range(0, 96).map(i -> new int[]{31, i / 12 % 4 == 3 ? 29 : 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31}[i % 12]).boxed().toList() instanceof List<Integer> cal
            && Collections.indexOfSubList(cal, v) >= 0 ? "Yes" : "No");
    }
}
