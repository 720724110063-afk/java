import java.util.Arrays;
public class Main {
    public static void main(String[] args) {
        int[] numbers = {
            10, 20, 30, 40, 50, 60, 70
        };
        int fromIndex = 1;
        int toIndex = 6;
        int key = 45;
        int result = Arrays.binarySearch(
            numbers, fromIndex, toIndex, key
        );
        if (result >= 0) {
            System.out.println("Element found at index: "
                    + result);
        }
        else {
            int insertionPoint = -result - 1;
            System.out.println("Element not found");
            System.out.println("Insertion Point: "
                    + insertionPoint);
        }
    }
}
