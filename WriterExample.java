import java.io.FileWriter;
import java.io.Writer;

public class WriterExample {
    public static void main(String[] args) {
        try {
            // Create a Writer object using FileWriter
            Writer writer = new FileWriter("Dvarshi.txt");

            // The text we want to write
            String text = "Hello, this is an example using Writer class in Java.";

            // Write the text into the file
            writer.write(text);

            // Close the writer to release resources
            writer.close();

            System.out.println("File written successfully!");
        } catch (Exception e) {
            System.out.println("An error occurred: " + e);
        }
    }
}