 class Employee {
    void calculateSalary(){
        System.out.println("General employee salary");
    }
}
class FullTimeEmployee extends Employee{
    @Override 
    void calculateSalary(){
        System.out.println("Full Time Emplotee Salary is : 30000");
    }
}
class PartTimeEmployee extends Employee{
    @Override 
    void calculateSalary(){
 System.out.println("Partl Time Emplotee Salary is : 15000");
    }
}
public class EmployeeSalariee {
public static void main(String[] args) {
    Employee e;
    e= new Employee();
    e.calculateSalary();
    e=new FullTimeEmployee();
    e.calculateSalary();
    e=new PartTimeEmployee();
    e.calculateSalary();
}
    
}


