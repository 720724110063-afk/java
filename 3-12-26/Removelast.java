
import java.util.Scanner;

public class Removelast {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int[] ar = new int[n];

        for (int i = 0; i < n; i++) {
            ar[i] = sc.nextInt();
        }

        int spikes = sc.nextInt();

        for (int i = 0; i < n; i++) {

            ar[i] = ar[i] >> spikes;

        }

        for (int i = 0; i < n; i++) {
            System.out.print(ar[i] + " ");
        }

        sc.close();
    }
}