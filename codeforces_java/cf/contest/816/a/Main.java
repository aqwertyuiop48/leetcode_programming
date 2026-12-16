import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && (Integer) ((raw[0] - 48) * 600 + (raw[1] - 48) * 60 + (raw[3] - 48) * 10 + raw[4] - 48) instanceof Integer s
                ? IntStream.range(0, 1440).filter(t -> (s + t) % 1440 / 60 / 10 == (s + t) % 60 % 10 && (s + t) % 1440 / 60 % 10 == (s + t) % 60 / 10).findFirst().getAsInt() : "");
    }
}
