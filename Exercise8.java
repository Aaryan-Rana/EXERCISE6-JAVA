//Convert A String to int safely and handle invalid input.

public class Exercise8 {
    public static void main(String[] args) {
        String name = "Aaryan";
        try {
            int number = Integer.parseInt(name);
            System.out.println("Converted number: " + number);
        } catch (NumberFormatException e) {
            System.out.println("Invalid input: " + name + " is not a valid integer.");
        }
    }
}
