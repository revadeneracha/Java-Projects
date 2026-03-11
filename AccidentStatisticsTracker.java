package PROJECT_OUTPUT;
import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class AccidentStatisticsTracker {
    public static final String FILE_NAME = "accident_data.txt";
    public static ArrayList<String[]> accidents = new ArrayList<>();

    public static void main(String[] args) {
        loadAccidentsFromFile();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- Accident Statistics Tracker ---");
            System.out.println("1. Add Accident");
            System.out.println("2. Display All Accidents");
            System.out.println("3. Search Accidents by Date");
            System.out.println("4. Search Accidents by Location");
            System.out.println("5. Save and Exit");
            System.out.print("Choose an option: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (choice) {
                case 1:
                    addAccident(scanner);
                    break;
                case 2:
                    displayAllAccidents();
                    break;
                case 3:
                    searchAccidentsByDate(scanner);
                    break;
                case 4:
                    searchAccidentsByLocation(scanner);
                    break;
                case 5:
                    saveAccidentsToFile();
                    System.out.println("Data saved. Exiting...");
                    return;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }

    private static void addAccident(Scanner scanner) {
        System.out.print("Enter date (YYYY-MM-DD): ");
        String date = scanner.nextLine();

        System.out.print("Enter location: ");
        String location = scanner.nextLine();

        System.out.print("Enter severity (Low/Medium/High): ");
        String severity = scanner.nextLine();

        System.out.print("Enter number of vehicles involved: ");
        String vehiclesInvolved = scanner.nextLine();

        accidents.add(new String[]{date, location, severity, vehiclesInvolved});
        System.out.println("Accident added successfully.");
    }

    private static void displayAllAccidents() {
        if (accidents.isEmpty()) {
            System.out.println("No accident records found.");
        } else {
            System.out.println("\n--- Accident Records ---");
            for (String[] accident : accidents) {
                System.out.println("Date: " + accident[0] + ", Location: " + accident[1] + ", Severity: " + accident[2] + ", Vehicles Involved: " + accident[3]);
            }
        }
    }

    private static void searchAccidentsByDate(Scanner scanner) {
        System.out.print("Enter date (YYYY-MM-DD) to search: ");
        String date = scanner.nextLine();

        boolean found = false;
        System.out.println("\n--- Accidents on " + date + " ---");
        for (String[] accident : accidents) {
            if (accident[0].equals(date)) {
                System.out.println("Date: " + accident[0] + ", Location: " + accident[1] + ", Severity: " + accident[2] + ", Vehicles Involved: " + accident[3]);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No accidents found on this date.");
        }
    }

    private static void searchAccidentsByLocation(Scanner scanner) {
        System.out.print("Enter location to search: ");
        String location = scanner.nextLine();

        boolean found = false;
        System.out.println("\n--- Accidents in " + location + " ---");
        for (String[] accident : accidents) {
            if (accident[1].equalsIgnoreCase(location)) {
                System.out.println("Date: " + accident[0] + ", Location: " + accident[1] + ", Severity: " + accident[2] + ", Vehicles Involved: " + accident[3]);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No accidents found in this location.");
        }
    }

    private static void saveAccidentsToFile() {
        File file = new File(FILE_NAME);
        if (file.canWrite() || !file.exists()) {
            PrintWriter writer = null;
            try {
                writer = new PrintWriter(new FileWriter(FILE_NAME));
                for (String[] accident : accidents) {
                    writer.println(String.join(",", accident));
                }
                writer.close();
            } catch (IOException e) {
                System.out.println("Error saving data.");
            }
        } else {
            System.out.println("File cannot be written.");
        }
    }

    private static void loadAccidentsFromFile() {
        File file = new File(FILE_NAME);
        if (file.exists() && file.canRead()) {
            BufferedReader reader = null;
            try {
                reader = new BufferedReader(new FileReader(FILE_NAME));
                String line;
                while ((line = reader.readLine()) != null) {
                    accidents.add(line.split(","));
                }
                reader.close();
            } catch (IOException e) {
                System.out.println("Error loading data.");
            }
        } else {
            System.out.println("File does not exist or cannot be read.");
        }
    }
}
