/*Create a class Person with firstName and lastName as data members.
 Override the toString() method to return the full name of the person.
  Define constructors to take appropriate parameters.
*/
public class Person {
    private String firstName;
    private String lastName;

    // Constructor to initialize firstName and lastName
    public Person(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
    }

    // Overriding the toString() method
    @Override
    public String toString() {
        return firstName + " " + lastName;
    }

    // Main method to test the class
    public static void main(String[] args) {

        // Create an object of Person
        Person p = new Person("Swati", "Gumme");

        // Print the full name using toString method
        System.out.println("Full Name: " + p.toString());
    }
}