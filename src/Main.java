import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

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

                        shelter[dogCount] = new Dog(name, age, breed);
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
