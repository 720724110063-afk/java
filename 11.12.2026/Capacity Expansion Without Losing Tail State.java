import java.util.Arrays;
public class Main {
    public static void main(String[] args) {
        int[] original = {10, 20, 30};
        System.out.println("Original Array: "
                + Arrays.toString(original));
        int newCapacity = 5;
        if (newCapacity < original.length) {
            throw new IllegalArgumentException(
                "New capacity cannot be smaller");
        }
        int[] expanded = Arrays.copyOf(original, newCapacity);
        System.out.println("Expanded Array: "
                + Arrays.toString(expanded));
        System.out.println("Original Length: "
                + original.length);
        System.out.println("New Length: "
                + expanded.length);
    }
}
