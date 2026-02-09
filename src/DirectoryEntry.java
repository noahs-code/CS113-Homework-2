/*
 * DirectoryEntry.java - Acts as a template for  each individual objects in the ArrayList in AddressBook. Includes setters and getters as well for more modularity, as well as a toString, which helps with displaying the data in the console more easily.
 *
 * @author Noah Shew
 * @version 1.0
 */

public class DirectoryEntry {
    //INSTANCE VARIABLES
    public String name;
    public String number;

    //Full Constructor
    /* DirectoryEntry - Acts as the main constructor for the DirectoryEntry class, and stores the provided name and number strings inside the object.
     *
     * @param name - this variable represents the String that has been provided to represent the name.
     * @param number - this variable represents the String that has been provided for the number.
     */
    public DirectoryEntry(String name, String number){
        this.name = name;
        this.number = number;
    }

    //Setters
    /* setAll - This calls on the other two constructors, and acts as a more centralized constructor method
     *
     * @param name - this variable represents the String that has been provided to represent the name.
     * @param number - this variable represents the String that has been provided for the number.
     */
    public boolean setAll(String name, String number){
        return this.setName(name) && this.setNumber(number);
    }

    /* setName - sets the data provided to the name variable inside the DirectoryEntry class
     *
     * @param name - this variable represents the String that has been provided to represent the name.
     * @return true - if the data provided is valid, then it indicates a successful 'setting' of the data
     * @return false - if the data provided is invalid, it indicates that it was not able to set the data
     */
    public boolean setName(String name){
        if(name != null){
            this.name = name;
            return true; //true indicates that the data provided was valid and was not empty
        } else {
            return false; //if return false then the data was not valid when provided.
        }
    }

    /* setNumber - sets the data provided to the number variable inside the DirectoryEntry class
     *
     * @param number - this variable represents the String that has been provided for the number.
     * @return true - if the data provided is valid, then it indicates a successful 'setting' of the data
     * @return false - if the data provided is invalid, it indicates that it was not able to set the data
     */
    public boolean setNumber(String number){
        if(number != null){
            this.number = number;
            return true; //true indicates that the data provided was valid and was not empty
        } else {
            return false; //if return false then the data was not valid when provided.
        }
    }

    //GETTERS
    /* getName - As the name implies, provides the name data from the specific DirectoryEntry object it is being called from
     *
     * @return - returns the name value of the specific DirectoryEntry object being called.
     */
    public String getName(){
        return this.name;
    }

    /* getNumber - As the name implies, provides the number data from the specific DirectoryEntry object it is being called from
     *
     * @return - returns the number value of the specific DirectoryEntry object being called.
     */
    public String getNumber(){
        return this.number;
    }

    /* toString - takes the data from the DirectoryEntry class and turns it into a full string
     *
     * @return - returns a full, formatted string to make printing to the console easier
     */
    public String toString(){
        return String.format("Name: %s%nNumber: %s", name, number);
    }

}
