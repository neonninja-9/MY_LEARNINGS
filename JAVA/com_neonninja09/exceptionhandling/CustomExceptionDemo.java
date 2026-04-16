package exceptionhandling;

public class CustomExceptionDemo {
    private static class InvalidAgeException extends Exception {
        InvalidAgeException(String message) {
            super(message);
        }
    }

    public static void validateAge(int age) throws InvalidAgeException {
        if (age < 18) {
            throw new InvalidAgeException("Candidate must be at least 18 years old");
        }
    }

    public static void main(String[] args) {
        int age = 16;

        try {
            validateAge(age);
            System.out.println("Age is valid");
        } catch (InvalidAgeException exception) {
            System.out.println(exception.getMessage());
        }
    }
}
