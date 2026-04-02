class Car {
    String name;
    String type;
    int numOfExhaust = 1;  //Default value now became 1
    double engine; //Ex : 1.2L engine
    private int numOFWheels = 4; // Generally fixed for cars (numOfWheels can't be accessed outside this class)
    void print() {  //also a getter (getting the value and printing it)
        System.out.println("Number of wheels : " + numOFWheels);
    }
    int getNumOfWheels() {   //Getter
        return numOFWheels;
    }
    void setNumOfWheels(int numOfWheels) {  //Setter
        this.numOFWheels = numOfWheels;
    }
}

public class PrivateKeyword {
    
    static class Student {  //Part of outer class : PrivateKeyword (its private members can be accessed by outer class)
        String name;
        private int rollNuber;
    }

    public static void main(String[] args) {
        Student s1 = new Student();
        s1.rollNuber = 5;   //Outer class can access private members of inner class
        // System.out.println(s1.rollNuber);
        Car c1 = new Car();
        c1.numOfExhaust = 4;
        Car c2 = new Car();
        // System.out.println(c1.numOfExhaust);
        // System.out.println(c2.numOfExhaust);
        c1.print();
        c1.setNumOfWheels(6);
        c1.print();
        c2.print();
        c2.setNumOfWheels(8);
        c2.print();
        c1.print();
        System.out.println("Number of wheels in c1 : " + c1.getNumOfWheels());
        System.out.println("Number of wheels in c2 : " + c2.getNumOfWheels());
    }
}
