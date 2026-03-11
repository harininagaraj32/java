public class MultipleCatch {
    public static void main(String[] args) {
        try {
            int[] numbers = {1, 2, 3};
            System.out.println(numbers[3]); 
            int result = 10 / 0;            
        } 
        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array index is out of bounds! The exception is: " + e.getMessage());
        } 
        catch (ArithmeticException e) {
            System.out.println("Arithmetic error: division by zero! The exception is: " + e.getMessage());
        } 
        catch (Exception e) {
            System.out.println("An unexpected error occurred: " + e.getMessage());
        }

        System.out.println("Program execution continues after the try-catch block");
    }
}

