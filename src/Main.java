
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner keyboard = new Scanner(System.in);
        Scanner fileScanner = null;

        int attempts = 0;

        while (attempts < 3) {

            System.out.print("Enter file name: ");
            String fileName = keyboard.nextLine();

            try {
                fileScanner = new Scanner(new File(fileName));
                break;

            } catch (FileNotFoundException e) {
                attempts++;

                System.out.println("File not found. Please try again.");

                if (attempts == 3) {
                    System.out.println("Three unsuccessful attempts. Program terminated.");
                    System.exit(1);
                }
            }
        }

        try {
            StringBuilder contents = new StringBuilder();

            while (fileScanner.hasNextLine()) {
                contents.append(fileScanner.nextLine()).append("\n");
            }

            System.out.println("\nFile contents:");
            System.out.println(contents);

            Scanner data = new Scanner(contents.toString());

            if (!data.hasNextDouble()) {
                throw new Exception("Invalid or missing first side.");
            }
            double a = data.nextDouble();

            if (!data.hasNextDouble()) {
                throw new Exception("Invalid or missing second side.");
            }
            double b = data.nextDouble();

            if (!data.hasNextDouble()) {
                throw new Exception("Invalid or missing third side.");
            }
            double c = data.nextDouble();

            if (data.hasNext()) {
                throw new Exception("The file contains extra data.");
            }

            if (a <= 0 || b <= 0 || c <= 0) {
                throw new Exception("Triangle sides must be positive.");
            }

            if (a + b <= c || a + c <= b || b + c <= a) {
                throw new Exception("The given sides cannot form a triangle.");
            }

            double perimeter = a + b + c;

            System.out.println("Triangle perimeter: " + perimeter);

            data.close();
            fileScanner.close();

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            System.exit(1);
        }

        keyboard.close();
    }
}
