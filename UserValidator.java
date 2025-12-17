import java.util.regex.Pattern;
public class UserValidator {
    public boolean validateFirstName(String firstName) {
        return Pattern.matches("^[A-Z][a-z]{2,}$", firstName);
    }
}
