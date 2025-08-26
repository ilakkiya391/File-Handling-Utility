
import java.io.*;
import java.util.Scanner;

public class filehandlingutility {

    // File name to be used for demonstration
    private static final String FILE_NAME = "demo.txt";

    // Scanner for user input
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;

        do {
            System.out.println("\n===== File Handling Utility =====");
            System.out.println("1. Write to File");
            System.out.println("2. Read from File");
            System.out.println("3. Modify File");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    writeToFile();
                    break;
                case 2:
                    readFromFile();
                    break;
                case 3:
                    modifyFile();
                    break;
                case 4:
                    System.out.println("Exiting... Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        } while (choice != 4);
    }

    /**
     * Write new content to file (creates file if not exists).
     */
    private static void writeToFile() {
        try {
            System.out.println("Enter text to write into file:");
            String data = sc.nextLine();

            FileWriter fw = new FileWriter(FILE_NAME, false); // overwrite mode
            fw.write(data);
            fw.close();

            System.out.println("File written successfully!");
        } catch (IOException e) {
            System.out.println("Error writing file: " + e.getMessage());
        }
    }

    /**
     * Read and display file content.
     */
    private static void readFromFile() {
        try {
            File file = new File(FILE_NAME);
            if (!file.exists()) {
                System.out.println("File does not exist. Please write first.");
                return;
            }

            BufferedReader br = new BufferedReader(new FileReader(file));
            String line;
            System.out.println("\n--- File Content ---");
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
            br.close();
            System.out.println("--------------------\n");
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }

    /**
     * Modify file content (append or overwrite).
     */
    private static void modifyFile() {
        try {
            System.out.println("Choose Modify Option:");
            System.out.println("1. Overwrite File");
            System.out.println("2. Append to File");
            int option = sc.nextInt();
            sc.nextLine(); // consume newline

            System.out.println("Enter new content:");
            String data = sc.nextLine();

            boolean append = (option == 2);
            FileWriter fw = new FileWriter(FILE_NAME, append);
            fw.write(data + "\n");
            fw.close();

            System.out.println("File modified successfully!");
        } catch (IOException e) {
            System.out.println("Error modifying file: " + e.getMessage());
        }
    }
}
