import java.io.*;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.Scanner;

import static java.nio.file.StandardOpenOption.CREATE;

public class ProductWriter {
    public static void main(String[] args) {
        ArrayList<String> products = new ArrayList<>();
        Scanner in = new Scanner(System.in);

        File workingDirectory = new File(System.getProperty("user.dir"));
        Path file = Paths.get(workingDirectory.getPath() + "\\src\\ProductTestData.txt");

        boolean done = false;

        do {
            String id = SafeInput.getNonZeroLenString(in, "Enter the product ID [6 digits]");
            String name = SafeInput.getNonZeroLenString(in, "Enter the product name");
            String description = SafeInput.getNonZeroLenString(in, "Enter the product description");
            double cost = SafeInput.getDouble(in, "Enter the product cost");

            String record = id + ", " + name + ", " + description + ", " + cost;
            products.add(record);

            done = SafeInput.getYNConfirm(in, "Are you done?");
        } while (!done);

        try (BufferedWriter writer = Files.newBufferedWriter(file, CREATE)) {
            for (String rec : products) {
                writer.write(rec, 0, rec.length());
                writer.newLine();
            }
            System.out.println("Product data file written!");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}