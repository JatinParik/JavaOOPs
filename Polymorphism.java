class Greeting {
    void speak() {   //what to speak when you greet someone initially
        System.out.println("Hey, How are you?");
    }
}

class Humans {
    void speak() {   //what humans speak
        System.out.println("Language");
    }
    void speak(int a) {
        //As parameter is different we can make methods of same identifier
    }
    //Both method have same name but their work is different, this is called Polymorphism
 }

 class Animal {
    void sound() {
        System.out.println("Animal makes sounds");  //Same method can be created in its child class whose usecase can be different
    }
 }

 class Dog extends Animal {
    void sound() {
        System.out.println("Dog barks");  //same method name as in its parent class but have its own differnt use
    }
 }

public class Polymorphism {
    
    public static void main(String[] args) {
        Greeting g = new Greeting();
        Humans h = new Humans();
        g.speak(); 
        h.speak();
        //Both have same method names but their depiction is different in their respective classes 
        //This is called Polymorphism (Same name can have different meanings)
    }
}
