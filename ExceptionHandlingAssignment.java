import java.io.File;
import java.io.PrintWriter;
import java.io.FileNotFoundException;
import java.util.HashMap;
import java.util.Scanner;

public class ExceptionHandlingAssignment {

    public static void main(String[] args) {

        // HashMap to store Product Sales
        HashMap<String, Integer> salesMap = new HashMap<>();

        try {

            // Open file
            File file = new File("C:\\Users\\DELL\\Desktop\\ECOM_DATASHEET.txt");
            Scanner sc = new Scanner(file);

            // Skip heading line
            if (sc.hasNextLine()) {
                sc.nextLine();
            }

            // Read file data
            while (sc.hasNextLine()) {

                String line = sc.nextLine().trim();

                // Skip empty lines
                if (line.isEmpty()) {
                    continue;
                }

                String[] parts = line.split("\\s+");

                // Exception handling for invalid data
                try {

                    String region = parts[6];
                    String product = parts[7] + " " + parts[8];
                    int amount = Integer.parseInt(parts[9]);

                    // Create key
                    String key = region + " | " + product;

                    // Store total sales
                    salesMap.put(key,
                            salesMap.getOrDefault(key, 0) + amount);

                }

                // Handle number format error
                catch (NumberFormatException e) {

                    System.out.println("Invalid amount found in file.");
                }

                // Handle array index error
                catch (ArrayIndexOutOfBoundsException e) {

                    System.out.println("Incomplete data in line.");
                }
            }

            sc.close();

            // Display Data
            System.out.println("===== Sales Summary =====");

            for (String key : salesMap.keySet()) {

                System.out.println(key + " -> Rs."
                        + salesMap.get(key));
            }

            // Add new entry
            String newKey = "South | Product E";

            salesMap.put(newKey,
                    salesMap.getOrDefault(newKey, 0) + 50);

            System.out.println("\nNew Entry Added Successfully!");

            // Delete entry
            String removeKey = "North | Product D";

            if (salesMap.containsKey(removeKey)) {

                salesMap.remove(removeKey);

                System.out.println("Entry Deleted Successfully!");
            }

            // Write output file
            PrintWriter pw =
                    new PrintWriter(new File("SALES_SUMMARY.txt"));

            pw.println("Region & Product | Total Sales");
            pw.println("--------------------------------");

            for (String key : salesMap.keySet()) {

                pw.println(key + " -> Rs."
                        + salesMap.get(key));
            }

            pw.close();

            System.out.println("\nFile saved successfully!");

        }

        // File not found exception
        catch (FileNotFoundException e) {

            System.out.println("Error: File not found.");
        }

        // General exception
        catch (Exception e) {

            System.out.println("Unexpected Error: "
                    + e.getMessage());
        }
    }
}