class AgeException extends Exception {
    public AgeException(String message) {
        super(message);
    }
}

public class CustomCheckedExceptionExample {
    static void checkAge(int age) throws AgeException {
        if (age < 18) {
            throw new AgeException("You must be 18 or older to register.");
        }
        System.out.println("Registration successful.");
    }

    public static void main(String[] args) {
        try {
            checkAge(19);
        } catch (AgeException e) {
            System.out.println("Custom Exception Caught: " + e.getMessage());
        }
    }
}
