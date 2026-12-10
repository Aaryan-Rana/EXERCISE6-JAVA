//USE A STATIC BLOCK TO INITIALIZE A CONFIGURATION MESSAGE.

public class Exercise4 {
    public static void main(String[] args) {
        new student();
    }
}

class student {
    static {
        String configmessage = "CONFIGURATION MESSAGE INITIALIZED";
        System.out.println("Configuration message: " + configmessage);
    }
}
