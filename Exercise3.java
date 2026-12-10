//CREATE A STATIC collegeName and an instance studentName, CREATE THREE OBJECTS AND DEMONSTRATE SHARED VS INDIVIDUAL VALUES

public class Exercise3 {
    public static void main(String[] args) {
        Student obj = new Student("Aaryan");
        Student obj1 = new Student("Rohit");
        Student obj2 = new Student("Rohit");
        Student.showCollegename();
        System.out.println(obj.studentname);
        System.out.println(obj1.studentname);
        System.out.println(obj2.studentname);
    }
}

class Student {
    static String Collegename = "Saraswati"; // SHARED VALUE
    String studentname; // INDIVIDUAL VALUE

    Student(String studentname) {
        this.studentname = studentname;
    }

    static void showCollegename() {
        System.out.println(Collegename);
    }
}
