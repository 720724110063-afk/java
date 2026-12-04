
import java.util.Scanner;

public class left {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int d = sc.nextInt();

        int[] ar = new int[n];

        for (int i = 0; i < n; i++) {
            ar[i] = sc.nextInt();
        }

        d = d % n;

        int[] result = new int[n];

        for (int i = 0; i < n; i++) {
            result[i] = ar[(i + d) % n];
        }

        for (int i = 0; i < n; i++) {
            System.out.print(result[i] + " ");
        }

        sc.close();
    }
}