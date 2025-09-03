import javax.swing.*;
import java.io.*;
import java.nio.file.*;

public class PersonReader {
    public static void main(String[] args) {
        JFileChooser chooser = new JFileChooser();
        File selectedFile;

        try {
            if (chooser.showOpenDialog(null) == JFileChooser.APPROVE_OPTION) {
                selectedFile = chooser.getSelectedFile();
                Path file = selectedFile.toPath();

                System.out.printf("%-8s %-12s %-12s %-6s %-4s%n",
                        "ID#", "Firstname", "Lastname", "Title", "YOB");
                System.out.println("====================================================");

                try (BufferedReader reader = Files.newBufferedReader(file)) {
                    String line;
                    while ((line = reader.readLine()) != null) {
                        String[] parts = line.split(",\\s*");
                        if (parts.length == 5) {
                            System.out.printf("%-8s %-12s %-12s %-6s %-4s%n",
                                    parts[0], parts[1], parts[2], parts[3], parts[4]);
                        }
                    }
                }
            } else {
                System.out.println("No file selected. Exiting.");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}