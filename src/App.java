import java.util.Date;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.io.BufferedWriter;
import java.io.BufferedReader;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {

        Date now = new Date();
        SimpleDateFormat localTime = new SimpleDateFormat("yyyy-MM-dd");
        String formattedDate = localTime.format(now);

        // The list where the file content that is read, and the file content to be
        ArrayList<Entry> content = new ArrayList<Entry>();

        // Greetings:
        System.out.println("Hello! These are the previous entries logged!");

        // Reading a File
        try {
            BufferedReader reader = new BufferedReader(new FileReader("../entries/entry.txt"));
            String fileContent;
            while ((fileContent = reader.readLine()) != null) {
                String[] parts = fileContent.split("~\\|\\|~");
                Entry entry = new Entry(parts[0], parts[1], parts[2]);

                // Copy by value so the values in array don't change;
                Entry listEntry = entry.deepCopy();
                content.add(listEntry);
                entry.display();
            }

            reader.close();
        } catch (IOException e) {
            e.printStackTrace();
        }

        // If the file is empty
        if (content.isEmpty()) {
            System.out.println("Oops! There are no logged entries yet...");
        }

        // Option to write to a file
        Scanner scanner = new Scanner(System.in);
        String decision;
        do {
            System.out.println("Would you like to write to a file (y/n)? ");
            decision = scanner.nextLine();

            switch (decision) {
                case "y":
                    // Writing to a File
                    try {
                        BufferedWriter writer = new BufferedWriter(new FileWriter("../entries/entry.txt"));

                        System.out.println("Enter the title: ");
                        String title = scanner.nextLine();

                        System.out.println("Enter the description: ");
                        String description = scanner.nextLine();

                        Entry newEntry = new Entry(formattedDate, title, description);
                        content.add(newEntry);

                        // Writing to the file
                        // The ~||~ symbol will be used to separate the contents of the file
                        for (Entry entry : content) {
                            writer.write(entry.getEntryDate());
                            writer.write("~||~");
                            writer.write(entry.getTitle());
                            writer.write("~||~");
                            writer.write(entry.getDescription());
                            writer.write("\n");
                        }

                        // Closing all entries
                        writer.close();
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                    break;

                case "n":
                    break;

                default:
                    System.out.println("Please enter y/n");
                    break;
            }
        } while (!decision.equals("n")); 

        scanner.close();
        System.out.println("Thank you for using this System!");
    }
}
