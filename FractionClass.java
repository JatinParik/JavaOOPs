import java.util.Scanner;

class Fraction {
   int num;
   int den;
   Fraction(int num, int den) {
      this.num = num;
      this.den = den;
   }
   Fraction() {}   //default constructor
   static Fraction add(Fraction f1, Fraction f2) {
    Fraction f3 = new Fraction(f1.num*f2.den + f2.num*f1.den, f1.den*f2.den);
    return f3;
   }
   static Fraction sub(Fraction f1, Fraction f2) {  //performs f1-f2
    Fraction f3 = new Fraction(f1.num*f2.den - f2.num*f1.den, f1.den*f2.den);
    return f3;
   }
   private int gcd(int x, int y) {
    //  if(y==0) {   if denominator = 0 then the fraction will be not defined and gcd makes no sense
    //     return -1;
    //  }
     if(x%y==0) {
        return y;
     }
     int ans = gcd(y, x%y);
     return ans;
   }
   void simplify() {  //To simplify a fraction divide its numerator and denomitor by their gcd or hcf
    int gcd = gcd(num, den);
    // if(gcd==-1) {      to handle the case of not defined fraction i.e denominator = 0
    //     System.out.println("Fraction not defined");
    //     return;
    // }
    num /= gcd;
    den /= gcd;
   }
   double decimalValue() {
    return ((double)num)/((double)den);
   }
   static Fraction multiply(Fraction f1, Fraction f2) {
    Fraction f3 = new Fraction(f1.num*f2.num, f1.den*f2.den);
    return f3;
   }
   static Fraction divide(Fraction f1, Fraction f2) {
    Fraction f3 = new Fraction(f1.num*f2.den, f1.den*f2.num);
    return f3;
   }
}


public class FractionClass {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Fraction f1 = new Fraction();
        Fraction f2 = new Fraction();
        System.out.print("Enter numerator of first fraction(f1) : ");
        f1.num = sc.nextInt();
        System.out.print("Enter denominator of first fraction(f1) : ");
        f1.den = sc.nextInt();
        System.out.println("First fraction : " + f1.num + "/" + f1.den);
        System.out.print("Enter numerator of second fraction(f2) : ");
        f2.num = sc.nextInt();
        System.out.print("Enter denominator of second fraction(f2) : ");
        f2.den = sc.nextInt();
        System.out.println("Second fraction : " + f2.num + "/" + f2.den);
        Fraction f3 = Fraction.add(f1, f2);  //f3 recieved reference of object returned by add()
        System.out.println("Addition of both fractions : " + f3.num + "/" + f3.den);
        f3.simplify();
        System.out.println("Simplified form : " + f3.num + "/" + f3.den);
        System.out.println("Decimal value of addition : " + f3.decimalValue());
        Fraction f4 = Fraction.sub(f1, f2);  //f4 recieved reference of object returned by sub()
        System.out.println("Subtraction of both fractions(f1-f2) : " + f4.num + "/" + f4.den);
        f4.simplify();
        System.out.println("Simplified form : " + f4.num + "/" + f4.den);
        System.out.println("Decimal value of subtraction : " + f4.decimalValue());
    }
}
