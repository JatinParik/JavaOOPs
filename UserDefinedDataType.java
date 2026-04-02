import java.util.Scanner;

class Student {   //User defined data type -> Stores multiple types of data
    String name;
    int val = 5;
    int rollNo;
    double cgpa;
    void print() {
        System.out.println("Name of student : " + name);
        System.out.println("Roll number of student : " + rollNo);
        System.out.println("Cgpa of student : " + cgpa);
    }
}

public class UserDefinedDataType {

    static void print(Student s) {
        System.out.println("Name of student : " + s.name);
        System.out.println("Roll number of student : " + s.rollNo);
        System.out.println("Cgpa of student : " + s.cgpa);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Student s = new Student();
        s.name = "Jatin";
        s.rollNo = 47;
        s.cgpa = 8.75;
        s.print();
        print(s);
    }
}