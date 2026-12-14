import java.util.Arrays;

public class Main {
    static String[] growQueue(String[] current, int newCapacity) {
        if (newCapacity < current.length) {
            throw new IllegalArgumentException("New capacity is too small");
        }
        return Arrays.copyOf(current, newCapacity);
    }

    public static void main(String[] args) {
        String[] current = {"Event-A", "Event-B", "Event-C"};
        String[] expanded = growQueue(current, 6);
        System.out.println(Arrays.toString(expanded));
    }
}
