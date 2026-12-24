import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(new String(System.in.readAllBytes()).trim().split("\\s+") instanceof String[] t && new HashSet<String>() instanceof HashSet<String> seen
                ? IntStream.range(1, t.length).mapToObj(i -> seen.add(t[i]) ? "NO" : "YES").collect(Collectors.joining("\n")) : "");
    }
}
