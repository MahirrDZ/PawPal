import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        if (MongoDBConnection.connect() != null) {
            System.out.println("TEST PROSAO!");
        } else {
            System.out.println("TEST NIJE PROSAO!");
        }
        MongoDBConnection.disconnect();

        Scanner upis = new Scanner(System.in); // Scanner for user input

        //Kreiranje niza
        Dog[] shelter = new Dog[5];
        int dogCount = 0;


        while (true) {

            //Meni
            System.out.println("Dog Shelter Management System");
            System.out.println("1. Add a dog");
            System.out.println("2. List all dogs");
            System.out.println("3. Exit");
            System.out.print("Choose an option: ");
            //Unos
            int choice = upis.nextInt();
            upis.nextLine();


            switch (choice) {
                case 1:
                    if (dogCount < shelter.length) {

                        System.out.print("Enter dog's name: ");
                        String name = upis.nextLine();
                        System.out.print("Enter dog's age: ");
                        int age = upis.nextInt();
                        upis.nextLine();
                        System.out.print("Enter dog's breed: ");
                        String breed = upis.nextLine();
                        System.out.print("Enter dog's gender: ");
                        String gender = upis.nextLine();
                        System.out.print("Enter dog's weight (in kg): ");
                        double weight = upis.nextDouble();
                        upis.nextLine();
                        System.out.print("Enter dog's size (small, medium, large): ");
                        String size = upis.nextLine();
                        System.out.print("Enter dog's arrival date (yyyy-MM-dd):");
                        String dateString = upis.nextLine();
                        LocalDate arrivalDate = LocalDate.parse(dateString);
                        System.out.print("Enter dog's adoption status (available, adopted, pending): ");
                        String adoptionStatus = upis.nextLine();
                        System.out.print("Enter any additional notes about the dog: ");
                        String notes = upis.nextLine();
                    
                        shelter[dogCount] = new Dog(dogCount + 1,name, age, breed, gender, weight,
                                size, arrivalDate, adoptionStatus, notes);

                        dogCount++;
                    
                        System.out.println("Dog added successfully!\n");
                    
                    } else {
                        System.out.println("The shelter is full! Cannot add more dogs.\n");
                    }
                    break;

                case 2:
                    if (dogCount == 0) {
                        System.out.println("No dogs in the shelter yet.\n");
                    } else {
                        System.out.println("Listing all dogs:");
                        for (int i = 0; i < dogCount; i++) {
                            shelter[i].printDetails();
                            System.out.println();
                        }
                    }
                    break;

                case 3:
                    System.out.println("Exiting ...");
                    upis.close();
                    return;

                default:
                    System.out.println("Invalid option. Please try again.\n");

            }
        }
    }
}
