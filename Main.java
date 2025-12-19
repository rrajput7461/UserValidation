public class Main {
    public static void main(String[] args) {
        UserValidator validator = new UserValidator();
        String[] emails = {
        "abc@yahoo.com",
        "abc-100@yahoo.com",
        "abc.100@yahoo.com",
        "abc111@abc.com",
        "abc-100@abc.net",
        "abc.100@abc.com.au",
        "abc@1.com",
        "abc@gmail.com.com",
        "abc+100@gmail.com"
};
        for (String email : emails) {
            System.out.println(email + " : " + validator.validateEmail(email));
        }
    }
}
