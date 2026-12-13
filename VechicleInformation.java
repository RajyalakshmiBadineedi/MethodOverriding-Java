class vechicle{
    void displayInfor(){
        System.out.println("This is a Vechicle");
    }
}
class Car extends vechicle{
    @Override 
     void displayInfor(){
        super.displayInfor();
        System.out.println("This is a Car");
    }
}
public class VechicleInformation {
   public static void main(String[] args) {
    vechicle v;
    v=new Car();
    v.displayInfor();
   } 
}
