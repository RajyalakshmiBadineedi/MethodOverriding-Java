class Employe{
   String employeName;
   Employe(String employeName) {
    this.employeName=employeName;
   }
   void calculateSalary(){
     System.out.println("Employee :"+employeName);
   }
}
class FullTimeEmploye extends Employe{
    int salary;
    FullTimeEmploye( String employeName,int salary){
        super(employeName);
        this.salary=salary;
    }
     @Override 
   void calculateSalary(){
     System.out.println("Employee :"+employeName);
     System.out.println("Full Time Employe Salary :"+salary);
   } 
}
class PartTimeEmploye extends Employe{
    int hourRate;
    int hours;
    PartTimeEmploye(String employeName,int hourRate,int hours){
        super(employeName);
        this.hourRate=hourRate;
        this.hours=hours;
    }
     @Override 
    void calculateSalary(){
     System.out.println("Employee :"+employeName);
     System.out.println(" Part Time Employe Salary :"+hourRate*hours);
   } 
}
public class EmployeSalaryCalcuation {
 public static void main(String[] args) {
    Employe e;
    e=new FullTimeEmploye("Raji",30000);
    e.calculateSalary();
    e=new PartTimeEmploye("Saidu", 300, 60);
    e.calculateSalary();
 }   
}
/*1. super() – Parent Constructor
Definition: super() is used to call the parent class constructor from the child class constructor.

Telugu lo: Child class object create chesinappudu, parent class variables initialize cheyadaniki parent constructor ni call chestham.
  */