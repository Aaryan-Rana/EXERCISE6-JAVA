//ACCEPT A STUDENTS FULL NAME,ROLL NUMBER, MARKS USING SCANNER.

import java.util.Scanner;
public class Exercise1 {
    public static void main(String[] args) {
        
    
    Scanner sc = new Scanner(System.in);

    System.out.println("Enter Name: ");
    String name = sc.nextLine();

    System.out.println("Enter RollNo.: ");
    int rollno = sc.nextInt();

    System.out.println("Enter marks");
    double marks = sc.nextDouble();

    System.out.println("Name: "+name);
     System.out.println("Rollno.:"+rollno);
      System.out.println("Marks: "+marks);
        sc.close();
}
}
