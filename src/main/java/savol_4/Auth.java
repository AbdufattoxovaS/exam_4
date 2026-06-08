package savol_4;
import java.util.ArrayList;
import java.util.Scanner;

public class Auth {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<User> users = new ArrayList<>();

        users.add(new User("Ali", "cat"));
        users.add(new User("Gani", "dog"));

        int count = 0;
        long start = 0;

        while (true) {
            if (System.currentTimeMillis() < start) {
                System.out.println("You are blocked");
                return;
            }

            System.out.print("Login: ");
            String login = sc.nextLine();

            System.out.print("Parol: ");
            String password = sc.nextLine();

            boolean success = false;

            for (User user : users) {
                if (user.getLogin().equals(login)
                        && user.getPassword().equals(password)) {

                    success = true;
                    break;
                }
            }

            if (success) {
                System.out.println("success.");
                break;
            } else {
                count++;
                System.out.println("Login yoki parol xato.");
            }

            if (count >= 3) {
                System.out.println(
                        "3 marta xato kiritdingiz. 1 soatga bloklandingiz."
                );

                start = System.currentTimeMillis() + 10000;
                count = 0;
            }
        }
    }
}
