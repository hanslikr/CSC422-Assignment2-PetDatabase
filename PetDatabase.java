// Sources:
//https://docs.oracle.com/javase/8/docs/api/java/util/Scanner.html
//https://docs.oracle.com/javase/8/docs/api/java/io/File.html
//https://docs.oracle.com/javase/8/docs/api/java/io/PrintWriter.html
//https://docs.github.com/en/issues
//https://docs.github.com/en/issues planning-and-tracking-with-projects



import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

public class PetDatabase {

    // arrays to store pet names and ages
    // maximum of 5 pets allowed
    static String[] names = new String[5];
    static int[] ages = new int[5];

    // keep track of how many pets are stored
    static int count = 0;

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // load pets from file when program starts
        loadFromFile();

        boolean running = true;

        // main menu 
        while (running) {

            System.out.println("Pet Database Program.");
            System.out.println("1) View all pets");
            System.out.println("2) Add new pets");
            System.out.println("3) Remove a pet");
            System.out.println("4) Exit program");
            System.out.print("Your choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); 

            if (choice == 1) {
                viewPets();
            } 
            else if (choice == 2) {
                addPets(scanner);
            } 
            else if (choice == 3) {
                removePet(scanner);
            } 
            else if (choice == 4) {

                // save pets to file before exiting
                saveToFile();

                System.out.println("Goodbye!");
                running = false;
            }
        }

        scanner.close();
    }

    // show all pets stored
    public static void viewPets() {

        System.out.println("************************");
        System.out.println("| ID | NAME      | AGE |");
        System.out.println("************************");

        // Loop through stored pets
        for (int i = 0; i < count; i++) {
            System.out.printf("| %2d | %-9s | %3d |\n", i, names[i], ages[i]);
        }

        System.out.println("************************");
        System.out.println(count + " rows in set.");
    }

    // add new pet to the db
    public static void addPets(Scanner scanner) {

        // continue to adding until db is full
        while (count < 5) {

            System.out.print("add pet (name, age): ");
            String input = scanner.nextLine();

            // stop[ adding when user types "done"
            if (input.equals("done")) {
                System.out.println(count + " pets added.");
                return;
            }

            // add space
            String[] parts = input.split(" ");

            // only allow 2 two values - have eror excpetion
            if (parts.length != 2) {
                System.out.println("Error: " + input + " is not a valid input.");
                continue;
            }

            String name = parts[0];
            int age;

            // make the entered age and integer - make exception!
            try {
                age = Integer.parseInt(parts[1]);
            } 
            catch (NumberFormatException e) {
                System.out.println("Error: " + input + " is not a valid input.");
                continue;
            }

            // age must be between 1 and 20 - make exception!
            if (age < 1 || age > 20) {
                System.out.println("Error: " + age + " is not a valid age.");
                continue;
            }

            // store pet in the array
            names[count] = name;
            ages[count] = age;
            count++;
        }

        // exception- database is full
        System.out.println("Error: Database is full.");
    }

    // remove a pet by ID
    public static void removePet(Scanner scanner) {

        viewPets();

        System.out.print("Enter the pet ID to remove: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        // confirm ID exsists
        if (id < 0 || id >= count) {
            System.out.println("Error: ID " + id + " does not exist.");
            return;
        }

        System.out.println(names[id] + " " + ages[id] + " is removed.");

        // move remaining pets to fill gap
        for (int i = id; i < count - 1; i++) {
            names[i] = names[i + 1];
            ages[i] = ages[i + 1];
        }

        count--;
    }

    // load the pets from text file at beginning of program
    public static void loadFromFile() {

        try {
            File file = new File("pets.txt");
            Scanner fileScanner = new Scanner(file);

            // go through each line and keep in arrays
            while (fileScanner.hasNextLine() && count < 5) {
                String line = fileScanner.nextLine();
                String[] parts = line.split(" ");

                names[count] = parts[0];
                ages[count] = Integer.parseInt(parts[1]);
                count++;
            }

            fileScanner.close();

        }  // incase file does not exist yet.. do nothing
        catch (IOException e) {
        }
    }

    // save pets to txt file when exit is chosen 
    public static void saveToFile() {

        try {
            PrintWriter writer = new PrintWriter("pets.txt");

            // addexit each pet to file
            for (int i = 0; i < count; i++) {
                writer.println(names[i] + " " + ages[i]);
            }

            writer.close();
        } 
        catch (IOException e) {
            System.out.println("Error saving file.");
        }
    }
}