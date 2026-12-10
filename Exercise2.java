//VALIDATE THAT ROLLNO. IS POSITIVE AND MARKS ARE BETWEEN 0 AND 100; REPEAT UNTIL VALID.

import java.util.Scanner;
public class Exercise2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int rollno;
        do{
        System.out.println("Enter Rollno.: ");
         rollno = sc.nextInt();
        if (rollno<=0) {
            System.out.println("ENTER A VALID ROLLNO.");}
        }while(rollno<=0);


        double marks;
            do{
        System.out.println("Enter Marks: ");
         marks = sc.nextDouble();
        if(marks<0 || marks>100){
            System.out.println("ENTER VALID MARKS");}
        }while(marks<0 || marks>100);
    

            System.out.println("RollNo.: "+rollno);
             System.out.println("Marks: "+marks);
             sc.close();
            }
        }