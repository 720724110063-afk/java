
import java.util.Scanner;

public class PythagoreanTriplets {

    static int gcd(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int limit = sc.nextInt();

        for (int m = 2; m * m + 1 <= limit; m++) {

            for (int n = 1; n < m; n++) {

                if (gcd(m, n) == 1 &&
                    (m - n) % 2 != 0) {

                    int a = m * m - n * n;
                    int b = 2 * m * n;
                    int c = m * m + n * n;

                    // Print multiples of the triplet
                    for (int k = 1; k * c <= limit; k++) {

                        System.out.println(
                            (k * a) + " " +
                            (k * b) + " " +
                            (k * c)
                        );
                    }
                }
            }
        }

        sc.close();
    }
}