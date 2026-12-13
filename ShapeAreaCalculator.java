class Shape{
    void calculateArea(){
    System.out.println("Calculating the area of shapes");
    }
}
class Circle extends Shape{
    int r;
    Circle(int r){
        this.r=r;
    }
    @Override 
    void calculateArea(){
    double pi =3.14;
    System.out.println("Area of circle  is : "+ pi*r*r);
}  
}
class Rectangle extends Shape{
    int l;
    int b;
    Rectangle(int l ,int b){
        this.l=l;
        this.b=b;
    }
    @Override 
    void calculateArea(){
    
    System.out.println("Area of Rectangle is :"+l*b);
    }
}
class Square extends Shape{
     int side;
     Square(int side){
        this.side=side;
     }
    @Override  
    void calculateArea(){
   
    System.out.println("Area of Square is :"+side*side); 
        }
        }
public class ShapeAreaCalculator {
 public static void main(String[] args) {
    Shape s;
    s=new Shape();
    s.calculateArea();
    s=new Circle(5);
    s.calculateArea();
     s=new Circle(10);
    s.calculateArea();
    s=new Rectangle(10,6);
    s.calculateArea();
     s=new Rectangle(6,10);
    s.calculateArea();
    s=new Square(4);
    s.calculateArea();
    s=new Square(4);
    s.calculateArea();
 }   
}
