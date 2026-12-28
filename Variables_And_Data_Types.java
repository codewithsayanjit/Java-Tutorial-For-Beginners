/*
 * Variables in Java:
 * - A variable is a named memory container that holds a value.
 * - Its value can change during program execution (unless declared with `final`).
 * - Syntax: dataType variableName = value;
 *   Example: int number = 8;
 *     - int         -> data type
 *     - number      -> variable name (identifier)
 *     - 8           -> stored value (literal)
 *
 * Rules for declaring a variable name (identifier):
 * - Must NOT begin with a digit (e.g., 1arry is invalid).
 * - Case-sensitive (e.g., Sayanjit and sayanjit are distinct variables).
 * - Must NOT be a reserved keyword (e.g., void, int, class).
 * - No whitespace allowed (e.g., Code With Sayanjit is invalid).
 * - Allowed characters: letters, digits (after first char), '_', and '$'.
 *
 * Categories of Data Types:
 * 1. Primitive (Intrinsic) - 8 built-in types storing raw values directly.
 * 2. Non-Primitive (Derived / Reference) - e.g., String, Arrays, Classes, Interfaces.
 *
 * Primitive Data Types (Java is statically typed):
 * 1. byte    | 1 byte  | -128 to 127
 * 2. short   | 2 bytes | -32,768 to 32,767
 * 3. int     | 4 bytes | -2,147,483,648 to 2,147,483,647
 * 4. long    | 8 bytes | -9,223,372,036,854,775,808 to 9,223,372,036,854,775,807
 * 5. float   | 4 bytes | ~±1.4E-45 to ±3.4028235E38 (needs 'f' or 'F' suffix)
 * 6. double  | 8 bytes | ~±4.9E-324 to ±1.7976931348623157E308 (default decimal type)
 ? 7. char    | 2 bytes | 0 to 65,535 (support unsigned UTF-16 character)
 * 8. boolean | JVM-dep | true or false
 */


public class Variables_And_Data_Types {

    public static void main(String[] args) {
        // Primitive data types (variables whose values can be reassigned during execution)
        byte smallNumber = 12; 
        short yearOffset = 26; 
        int age = 19; 
        long population = 1_400_000_000L; // long (8 bytes): requires 'L' suffix for large literals
        float weightKg = 65.5f; // float (4 bytes): requires 'f' suffix for decimal literals
        double height = 5.9; 
        char gender = 'M'; 
        boolean isStudent = true; // boolean (JVM-dependent): true or false

        // Non-primitive data type (reference to an object in memory)
        String name = "Sayanjit Jana"; 

        // Demonstrating that variables can be updated (case-sensitive identifiers)
        age = 20;
        String Name = "Sayanjit Jana (Updated)"; // Distinct variable from 'name'

        // Valid identifier rule examples (_, $)
        int _semester = 4;
        double $scholarship = 60000.0;

        System.out.println("Name: " + name);
        System.out.println("Name (case-sensitive): " + Name);
        System.out.println("Age: " + age);
        System.out.println("Height: " + height);
        System.out.println("Gender: " + gender);
        System.out.println("Is Student: " + isStudent);
        System.out.println("Small Number (byte): " + smallNumber);
        System.out.println("Year Offset (short): " + yearOffset);
        System.out.println("Population (long): " + population);
        System.out.println("Weight (float): " + weightKg);
        System.out.println("Semester (_semester): " + _semester);
        System.out.println("Scholarship ($scholarship): " + $scholarship);
    }
}
