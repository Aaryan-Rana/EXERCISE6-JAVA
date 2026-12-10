//DEMONSTRATE STATIC BLOCK, INSTANCE BLOCK, AND CONSTRUCTOR EXECUTION ORDER.

public class Exercise5 {
    public static void main(String[] args) {
        new example();
    }
}

class example {
    static {
        System.out.println("Static Block");
    }

    {
        System.out.println("Instance Block");
    }

    example() {
        System.out.println("Constructor");
    }
}
