package abstractTest1Pack;

import java.util.Scanner; // Required import

public class TestMain {
    public static void main(String[] args) {
        // Initialize the scanner object
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter greeting: ");
        String greetInput = scanner.next();
        
        XYZ xyz = new XYZ();
        xyz.FOO();
        
        // Modified to actually print the result to the console
        System.out.println(xyz.DAY(greetInput));
        
        scanner.close();
    }
}