import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new String(raw).trim() instanceof String s && (Integer) s.indexOf('1') instanceof Integer i
                ? (i >= 0 && s.substring(i).chars().filter(ch -> ch == '0').count() >= 6 ? "yes" : "no") : "");
    }
}
