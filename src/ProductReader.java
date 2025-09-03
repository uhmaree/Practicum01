import javax.swing.*;
import java.io.*;
import java.nio.file.*;

public class ProductReader {
    public static void main(String[] args) {
        JFileChooser chooser = new JFileChooser();
        File selectedFile;

        try {
            if (chooser.showOpenDialog(null) == JFileChooser.APPROVE_OPTION) {
                selectedFile = chooser.getSelectedFile();
                Path file = selectedFile.toPath();

                System.out.printf("%-8s %-15s %-35s %-8s%n",
                        "ID#", "Name", "Description", "Cost");
                System.out.println("======================================================================");

                try (BufferedReader reader = Files.newBufferedReader(file)) {
                    String line;
                    while ((line = reader.readLine()) != null) {
                        String[] parts = line.split(",\\s*");
                        if (parts.length == 4) {
                            System.out.printf("%-8s %-15s %-35s $%-8.2f%n",
                                    parts[0], parts[1], parts[2], Double.parseDouble(parts[3]));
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