import java.util.regex.Pattern;
public class UserValidator {
    public boolean validatePassword(String password) {
        return Pattern.matches(
                "^(?=.*[A-Z])(?=.*[0-9])(?=[^@#$%^&+=]*[@#$%^&+=][^@#$%^&+=]*$).{8,}$",
                password
        );
    }
}
