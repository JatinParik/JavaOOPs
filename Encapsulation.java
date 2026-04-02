class Cars {     
/*  This is called encapsulation where a class wraps
multiple datatypes and methods which dont have direct access
outside the class but have a controlled access using methods like 
getters and setters. This class can also have some non private datatypes
and methods. */
    private String name;
    private int engine;
    String type;
    String getName() {
        return name;
    }
    int getEngine() {
        return engine;
    }
    void setName(String n) {
        name = n;
    }
    void setEngine(int x) {
        engine = x;
    }
}

public class Encapsulation {
   
    public static void main(String[] args) {
        Cars c = new Cars();
        // c--> an object like a capsule which encapsulated multiple elements in it
    }
}
