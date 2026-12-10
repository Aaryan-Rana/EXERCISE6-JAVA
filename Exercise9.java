//COMPARE TWO String OBJECTS USING == AND equals() AND EXPLAIN DIFFERENCE BETWEEN THEM.

public class Exercise9 {
    public static void main(String[] args){
        String str1 = "Aaryan";
        String str2 = "Aaryan";
        System.out.println("Using ==: " + (str1 == str2));
        System.out.println("Using equals(): " + str1.equals(str2));
    }
}
