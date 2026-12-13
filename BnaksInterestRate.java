class Bank{
    void getInterestRate(){
    System.out.println("Dispalying  the Banks interest rates");
    }
}
class SBI extends Bank{
    @Override 
    void getInterestRate(){
        super.getInterestRate();
    System.out.println("The Interst Rate of SBI is returns 7%");
    }
}
class HDFC extends Bank{
    @Override 
  void getInterestRate(){
    System.out.println("The Interst Rate of SBI is returns 8%");
    }  
}
public class BnaksInterestRate {
 public static void main(String[] args) {
    Bank b;
    b=new SBI();
    b.getInterestRate();
    b=new HDFC();
    b.getInterestRate();
 }   
}
/*
1. super.method() – Parent Class Method
Definition: super.method() is used to call a method of the parent class from the child class.

Telugu lo: Parent class lo oka method undhi. Child class aa method ni override chesindhi. Kaani child method lo parent method functionality kuda kavali ante super.method() use chestham. */
