class SamsungPhone {
    String name;
    int numOfCameras;
    static int numOfPhones;  //Static items can be accessed using objects also but its not recommended as static items belongs to class not to objects
    //static members doesn't belongs to objects therefore no object creates their own copy of static members
    private static int numOfUnits;
    SamsungPhone() {
        numOfPhones++;
        numOfUnits++;
    }
    static int getNumOfUnits() {
          return numOfUnits;
    }
}

public class StaticKeyword {  //static keyword can't be used with outer classes as it doesn't makes any sense
    // static class School {....}  -> invalid 
    //but static keyword can be used for inner classes
    //For ex:
    class University {
        static class College {  // -> valid

        }
    }

    static void printH1() {
        System.out.println("HEllo");
    }
    
    public static void main(String[] args) {
        SamsungPhone s24Ultra = new SamsungPhone();
        System.out.println(SamsungPhone.numOfPhones);
        SamsungPhone m15 = new SamsungPhone();
        System.out.println(SamsungPhone.numOfPhones);
        SamsungPhone.numOfPhones = 5;   //Value of numOfPhones is changed.. to avoid this we can make it private and access it through a getter
        System.out.println(SamsungPhone.numOfPhones);
        System.out.println("Number of Units : " + SamsungPhone.getNumOfUnits());
    }
}
