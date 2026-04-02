class AppleProducts {
    String color;
    int colorOptions;
    double price;
}

class Iphones extends AppleProducts {  //Inherits all the properties of AppleProducts and have its own new properties too
    int numOfCameras;
    String chargingType;
    String displayType;
    int displaySize;
}

class Macbooks extends AppleProducts {  //Inherits all the properties of AppleProducts and have its own new properties too
    int displaySize;
    String chipset;
}

class SE_Series extends Iphones {  //Inherits all the properties of AppleProducts and Iphones and have its own new properties too
    boolean isFingerprintSensor;
}

public class Inheritance {
    public static void main(String[] args) {
        AppleProducts appleCloth = new AppleProducts();
        System.out.println(appleCloth.price);
        Iphones iphone17 = new Iphones();
        iphone17.price = 80000;  //Attribute of AppleProducts class
        iphone17.numOfCameras = 2; //Attribute of Iphones class
        Macbooks m1Air = new Macbooks();
        m1Air.price = 50000;  //Attribute of AppleProducts class
        m1Air.chipset = "m1";  //Attribute of Macbooks class
        SE_Series seAir = new SE_Series();
        seAir.price = 110000;  //Attribute of AppleProducts class
        seAir.numOfCameras = 1;  //Attribute of Iphones class
        seAir.isFingerprintSensor = false;  //Attribute of SE_Series class
    }
}
