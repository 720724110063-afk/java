
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] ar = new int[n];

        for (int i = 0; i < n; i++) {
            ar[i] = sc.nextInt();
        }

        boolean[] paired = new boolean[n];
        int count = 0;

        for (int i = 0; i < n; i++) {

            if (!paired[i]) {

                for (int j = i + 1; j < n; j++) {

                    if (ar[i] == ar[j] && !paired[j]) {

                        count++;
                        paired[i] = true;
                        paired[j] = true;

                        break;
                    }
                }
            }
        }

        System.out.println(count);
        sc.close();
    }
}