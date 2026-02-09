/*
 * AddressBook.java - This is the file where the Arraylist of all of the people in the directory is stored. It also contains methods that allow for the addition, deletion, editing, and locating of the people in the directory.
 *
 * ArrayList - Utilized to store DirectoryEntry objects and easily sort through them without leaving gaps in the array.
 *
 * @author Noah Shew
 * @version 1.0
 */

import java.util.ArrayList; //Import to utilize arraylists

public class AddressBook {
    //INSTANCE VARIABLES
    public static ArrayList<DirectoryEntry> theDirectory = new ArrayList<>(); //public to be accessed in main

    /* addEntry - this method accesses the ArrayList 'theDirectory' and uses the .add() modifier to add a new DirectoryEntry object to the ArrayList
     *
     * @param name - this variable represents the name String that has been provided to represent the name for the new entry.
     * @param number - this variable represents the number String that has been provided to represent the number for the new entry.
     */
    public static void addEntry(String name, String number){ //static to be called from main
        theDirectory.add(new DirectoryEntry(name, number)); //adds new entry at the newest available index
    }

    /* findEntryIndex - this method searches using a provided name String to find the index of the object that has a matching name String
     *
     * @param name - this variable represents the name String that has been provided to search for in each of the objects in the ArrayList.
     * @return i - returns the index value that the provided name String matches the object's name
     * @return -1 - indicates that a matching name could not be found. i.e. false
     */
    public static int findEntryIndex(String name){ //searches the arraylist by name to find the index of an entry
        for (int i = 0; i< theDirectory.size(); i++){ //uses for loop to search the whole index of the arraylist
            if (theDirectory.get(i).getName().equals(name)){ //searches the index of location i, gets the name, checks if it is equal to the name provided in the method call, and if true, progresses to return i
                return i; //Returns numerical index of the directory location of the name searched
            }
        }
        return -1; //If the 'if' statement above does not return i, automatically ending the method, this will then be called when the whole list has been searched, returning -1, which can be interpreted as false
    }

    /* deleteEntry - this method uses the .remove() modifier to remove a specific object in the ArrayList at a specific index
     *
     * @param index - this int is a stand in parameter that represents the provided index value when this method is being called
     */
    public static void deleteEntry(int index){ //deletes the entry at the specified index
        int realIndex = index - 1; //recalculates the actual index because the numbers listed in the console are 1 more than the actual index
        theDirectory.remove(realIndex); //removes the entry at the specified index, and ArrayList automatically shifts every other entry up one to fill the gap
    }

    /* updateEntry - this method uses the .set() modifier to edit/replace the values of an object at a specified index in the Arraylist
     *
     * @param index - this int is a stand in parameter that represents the provided index value when this method is being called
     * @param name - this variable represents the name String that has been provided to replace the current name.
     * @param number - this variable represents the number String that has been provided to replace the current number.
     */
    public static void updateEntry(int index, String name, String number){
        int realIndex = index - 1;
        DirectoryEntry newEntry = new DirectoryEntry(name, number);
        theDirectory.set(realIndex, newEntry);
    }

    /* displayAllEntries - this method runs through the whole arraylist and takes the name and number strings from each and prints it to the console to display all the data in the arraylist
     *
     * Then prints each object to the console until the whole arraylist has been printed
     */
    public static void displayAllEntries(){
        for (int i = 0; i < theDirectory.size(); i++){
            DirectoryEntry entry = theDirectory.get(i);

            String name = entry.getName();
            String number = entry.getNumber();
            int listNum = i + 1;

            System.out.printf("Entry %d:%nName: %s%nNumber: %s%n%n", listNum, name, number);
        }
    }

}
