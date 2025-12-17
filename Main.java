import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        UserValidator validator = new UserValidator();
        System.out.print("Enter Mobile Number: ");
        String mobile = scanner.nextLine();
        boolean result = validator.validateMobile(mobile);
        System.out.println(result);
    }
}
