//Write a varargs method that returns sum of any number of integer.

public class Exercise6 {
    public static void main(String[] args) {
        System.out.println("Sum of 1, 2, 3: " + sum(1, 2, 3));
        System.out.println("Sum of 4, 5: " + sum(4, 5));
        System.out.println("Sum of 6, 7, 8, 9: " + sum(6, 7, 8, 9));
    }

    public static int sum(int... numbers) {
        int total = 0;
        for (int num : numbers) {
            total += num;
        }
        return total;
    }
}
