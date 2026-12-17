class Logsecuritymanagementsys {

    String username;
    String password;

    int attemptCount = 0;
    boolean locked = false;

    static int maxAttempts;

    static {
        maxAttempts = 3;
        System.out.println("Security Policy Loaded");
        System.out.println("Maximum Login Attempts: " + maxAttempts);
        System.out.println("--------------------------");
    }

    Logsecuritymanagementsys(String user, String pass) {
        username = user;
        password = pass;
    }

    void login(String enteredPassword) {

        if (!isEligible(this)) {
            System.out.println(username + "'s Account is Locked");
            return;
        }

        if (password.equals(enteredPassword)) {
            System.out.println(username + " Login Successful");
            attemptCount = 0;
        } else {
            attemptCount++;

            System.out.println(username + " Incorrect Password");
            System.out.println("Attempts: " + attemptCount);

            if (attemptCount >= maxAttempts) {
                locked = true;
                System.out.println(username + "'s Account is Locked");
            }
        }

        System.out.println("--------------------------");
    }

    static boolean isEligible(Logsecuritymanagementsys user) {
        return !user.locked && user.attemptCount < maxAttempts;
    }

    public static void main(String[] args) {

        Logsecuritymanagementsys u1 =
            new Logsecuritymanagementsys("Gokul", "1234");

        Logsecuritymanagementsys u2 =
            new Logsecuritymanagementsys("Arun", "5678");

        Logsecuritymanagementsys u3 =
            new Logsecuritymanagementsys("Rahul", "9999");

        u1.login("1234");

        u2.login("1111");
        u2.login("2222");
        u2.login("5678");

        u3.login("1111");
        u3.login("2222");
        u3.login("3333");

        System.out.println("Login Eligibility:");

        System.out.println("Gokul: " + isEligible(u1));
        System.out.println("Arun: " + isEligible(u2));
        System.out.println("Rahul: " + isEligible(u3));
    }
}
