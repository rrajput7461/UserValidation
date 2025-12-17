import java.util.regex.Pattern;
public class UserValidator {
    public boolean validateEmail(String email) {
        return Pattern.matches(
                "^[a-z]+([._][a-z]+)?@[a-z]+\\.[a-z]{2,}(\\.[a-z]{2})?$",
                email
        );
    }
}
