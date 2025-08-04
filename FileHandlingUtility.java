import java.io.*;
import java.nio.file.*;

public class FileHandlingUtility {

    /**
     * Writes text content to a file.
     * If the file exists, it will overwrite the content.
     *
     * @param filename Name of the file to write
     * @param content  Text content to write into the file
     */
    public static void writeFile(String filename, String content) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename))) {
            writer.write(content);
            System.out.println("Successfully wrote to the file: " + filename);
        } catch (IOException e) {
            System.err.println("Error writing to file: " + e.getMessage());
        }
    }

    /**
     * Reads the content of a file and returns it as a String.
     *
     * @param filename Name of the file to read
     * @return File content as String, or null if an error occurs
     */
    public static String readFile(String filename) {
        StringBuilder content = new StringBuilder();
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = reader.readLine()) != null) {
                content.append(line).append(System.lineSeparator());
            }
            System.out.println("Successfully read the file: " + filename);
        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
            return null;
        }
        return content.toString();
    }

    /**
     * Appends text to the end of an existing file.
     *
     * @param filename Name of the file to append
     * @param content  Text content to append
     */
    public static void appendToFile(String filename, String content) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename, true))) {
            writer.write(content);
            System.out.println("Successfully appended to the file: " + filename);
        } catch (IOException e) {
            System.err.println("Error appending to file: " + e.getMessage());
        }
    }

    /**
     * Replaces all occurrences of a target string with a replacement string in a file.
     *
     * @param filename    Name of the file to modify
     * @param target      String to find in the file
     * @param replacement String to replace the target with
     */
    public static void modifyFile(String filename, String target, String replacement) {
        try {
            Path path = Paths.get(filename);
            String content = Files.readString(path);
            content = content.replace(target, replacement);
            Files.writeString(path, content);
            System.out.println("Successfully modified the file: " + filename);
        } catch (IOException e) {
            System.err.println("Error modifying file: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        String filename = "example.txt";

        // Write initial content to the file
        String initialContent = "Hello World!\nWelcome to file handling in Java.\n";
        writeFile(filename, initialContent);

        // Read and print file content
        String content = readFile(filename);
        System.out.println("--- File Content ---");
        System.out.print(content);

        // Append some text
        String additionalContent = "This is appended text.\n";
        appendToFile(filename, additionalContent);

        // Read and print updated content
        content = readFile(filename);
        System.out.println("--- Updated File Content ---");
        System.out.print(content);

        // Modify the file content - replace "Hello" with "Hi"
        modifyFile(filename, "Hello", "Hi");

        // Read and print modified content
        content = readFile(filename);
        System.out.println("--- Modified File Content ---");
        System.out.print(content);
    }
}
