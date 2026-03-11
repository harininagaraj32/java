// User-defined Exception
class InvalidValueException extends RuntimeException {
    public InvalidValueException(String message) {
        super(message);
    }
}

public class UserDefinedE {

    public static void processData(int a, int b) {

        // Built-in exception example
        if (b == 0) {
            System.out.println("Attempting a built-in ArithmeticException..");
            int result = a / b;   // This will cause ArithmeticException
            System.out.println("Result: " + result);
        }

        // User-defined exception condition
        if (a < 0 || b < 0) {
            throw new InvalidValueException("Values must not be negative");
        }

        int result = a / b;
        System.out.println("Result: " + result);
    }

    public static void main(String[] args) {
        try {
            processData(10, 0);
        } catch (InvalidValueException e) {
            System.out.println("Caught user-defined exception: " + e.getMessage());
        } catch (ArithmeticException e) {
            System.out.println("Caught built-in exception: " + e.getMessage());
        }
    }
}