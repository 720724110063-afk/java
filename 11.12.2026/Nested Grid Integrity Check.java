import java.util.Arrays;
public class Main {
    public static void main(String[] args) {
        int[][] a = {
            {101, 25000},
            {102, 30000}
        };
        int[][] b = {
            {101, 25000},
            {102, 30000}
        };
        boolean result = Arrays.deepEquals(a, b);
        int hash1 = Arrays.deepHashCode(a);
        int hash2 = Arrays.deepHashCode(b);
        System.out.println("Arrays Equal: " + result);
        System.out.println("Hash Code of A: " + hash1);
        System.out.println("Hash Code of B: " + hash2);
    }
}
