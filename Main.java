import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        UserValidator validator = new UserValidator();
        System.out.print("Enter Email: ");
        String email = scanner.nextLine();
        boolean result = validator.validateEmail(email);
        System.out.println(result);
    }
}
