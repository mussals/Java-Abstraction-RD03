package abstractTest1Pack;

public class XYZ extends ABC {
    // Adding the required implementation of the abstract method
    @Override
    String DAY() {
        return "THURSDAY";
    }

    // Existing code kept
    String DAY(String greeting) {
        return greeting + " THURSDAY";
    }
}