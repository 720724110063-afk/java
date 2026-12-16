import java.util.Arrays;
public class Main {
    public static void main(String[] args) {
        byte[] a = {(byte) 200, 50, 30};
        byte[] b = {50, 50, 30};
        int result = Arrays.compareUnsigned(a, b);
        if (result < 0) {
            System.out.println("First array is smaller");
        }
        else if (result > 0) {
            System.out.println("First array is greater");
        }
        else {
            System.out.println("Both arrays are equal");
        }
        System.out.println("Comparison Result: " + result);
    }
}