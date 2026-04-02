class Student {
    String name;
    int rNo;
    double cgpa;
    //Polymorphism -> We can multiple constructors with different parameters
    Student() {  //1st constructor
    }
    Student(String name, int rNo) {  //2nd constructor
        this.name = name;
        this.rNo = rNo;
    }
    Student(double cgpa) {   //3rd constructor
        this.cgpa = cgpa;
    }
}

public class Constructor {
    
    public static void main(String[] args) {
        Student s1 = new Student("Jatin", 47);  //2nd constructor is called 
        System.out.println(s1.name);
        System.out.println(s1.rNo);
        Student s2 = new Student();   //1st constructor is called
        s2.name = "Raghav";
        s2.rNo = 34;
        System.out.println(s2.name);
        System.out.println(s2.rNo);
        Student s3 = new Student(8.9);   //3rd constructor is called
        System.out.println(s3.cgpa);
    }
}
