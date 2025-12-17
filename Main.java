import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        UserValidator validator = new UserValidator();
        System.out.print("Enter First Name: ");
        String firstName = scanner.nextLine();
        boolean result = validator.validateFirstName(firstName);
        System.out.println(result);
    }
}
