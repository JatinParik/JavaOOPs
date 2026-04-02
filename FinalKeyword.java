class Students {
    String name;
    int rNo;
    double cgpa;
    final String collegeName = "DTU";
    final void func() {    //This cannot be changed or overidden in a child class
      System.out.println("Check");
    }
    void func(int x) {     //This can be changed 
      System.out.println("check");
    }
}

public class FinalKeyword {
    
    public static void main(String[] args) {
        Students s1 = new Students();
      //  s1.collegeName = "NSUT";  -> not possible
        System.out.println(s1.collegeName);
        s1.func();
        s1.func(4);
    }
}
