import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(new String(System.in.readAllBytes()).trim().split("\\s+") instanceof String[] t && (Integer) Integer.parseInt(t[0]) instanceof Integer n
                ? Arrays.stream(t, 1, n + 1).map(s -> s.replace("u", "oo").replaceAll("k+h", "h")).distinct().count() : "");
    }
}
