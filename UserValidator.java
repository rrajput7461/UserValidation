import java.util.regex.Pattern;
public class UserValidator {
    public boolean validateMobile(String mobile) {
        return Pattern.matches("^[0-9]{2}\\s[0-9]{10}$", mobile);
    }
}
