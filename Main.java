import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        UserValidator validator = new UserValidator();
        System.out.print("Enter Password: ");
        String password = scanner.nextLine();
        boolean result = validator.validatePassword(password);
        System.out.println(result);
    }
}
