/*
 * Main.java - Not 'needed', but I added it to make the showcase of the directory easier to show by allowing for the usage of a scanner to read from the console.
 *
 * Scanner - Utilized to record inputs from the console, making the showcase of the code easier.
 *
 * @author Noah Shew
 * @version v1.0
 */

import java.util.Scanner;

void main() {
    Scanner scanner = new Scanner(System.in);
    boolean isActive = false;

    while(isActive != true) {
        System.out.println("What would you like to do?");
        System.out.println("1. Make a new entry.");
        System.out.println("2. Edit an entry.");
        System.out.println("3. Delete an entry.");
        System.out.println("4. Show the whole directory.");
        System.out.println("5. Find an entry based on a full name.");
        System.out.println("6. Exit program.");
        System.out.println("Enter your choice:");

        int choice = scanner.nextInt();

        switch(choice){ //switch statement means that it will ignore other entries and only consider valid 'choice' entries. a lot cleaner and easier to read than if and else-if statements
            case 1:
                System.out.println("Enter the full name:");
                String name = scanner.nextLine();
                name = scanner.nextLine();//acts as a buffer between the name and number scanners. allows them to be declared separately

                System.out.println("Enter the phone number:");
                String number = scanner.nextLine();

                AddressBook.addEntry(name, number);

                break;
            case 2:
                System.out.println("Enter the number of the entry you would like to edit:");
                int editNum = scanner.nextInt();
                scanner.nextLine(); //buffer

                System.out.println("Enter the new full name:");
                String newName = scanner.nextLine();

                System.out.println("Enter the new phone number:");
                String newNumber = scanner.nextLine();

                AddressBook.updateEntry(editNum, newName, newNumber);

                break;
            case 3:
                System.out.println("Enter the number of the entry you would like to delete:");
                int deleteNum = scanner.nextInt();

                AddressBook.deleteEntry(deleteNum);

                break;
            case 4:
                AddressBook.displayAllEntries();

                break;
            case 5:
                System.out.println("Enter the name of the person you are trying to find the entry for:");
                String searchName = scanner.nextLine(); //buffer to make sure the scanner reads properly, not sure why this works but it has to be like this
                searchName = scanner.nextLine();

                int index = AddressBook.findEntryIndex(searchName);
                System.out.println("The entry you are looking for is entry number " + (index + 1) + ".");

                break;
            case 6:
                System.out.println("Exiting program.");
                isActive = true;

                break;
            default:
                System.out.println("Invalid choice. Enter a number between 1 and 6");
        }
    }
    scanner.close(); //closing scanner when program finishes
}