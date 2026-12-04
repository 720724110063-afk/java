
import java.util.Scanner;

public class Massandvelocity {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        long total = 0;

        for (int i = 0; i < n; i++) {

            int mass = sc.nextInt();
            int velocity = sc.nextInt();

            int momentum = mass * velocity;

            total = total + momentum;
        }

        System.out.println(total);

        sc.close();
    }
}