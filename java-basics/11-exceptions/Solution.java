class InvalidCredentialsExceptionSolution extends RuntimeException {
    public InvalidCredentialsExceptionSolution(String message) {
        super(message);
    }
}

class LoginValidatorSolution {
    private String correctPassword;

    public LoginValidatorSolution(String correctPassword) {
        this.correctPassword = correctPassword;
    }

    public void validate(String enteredPassword) {
        if (!correctPassword.equals(enteredPassword)) {
            throw new InvalidCredentialsExceptionSolution("Invalid password");
        }
    }
}

public class Solution {
    public static void main(String[] args) {
        LoginValidatorSolution validator = new LoginValidatorSolution("secret123");

        try {
            validator.validate("wrongPassword");
        } catch (InvalidCredentialsExceptionSolution e) {
            System.out.println("Login failed: " + e.getMessage());
        }

        String[] ages = {"25", "thirty", "40"};
        for (String age : ages) {
            try {
                int parsedAge = Integer.parseInt(age);
                System.out.println("Valid age: " + parsedAge);
            } catch (NumberFormatException e) {
                System.out.println("Invalid age input: " + age);
            }
        }
    }
}
