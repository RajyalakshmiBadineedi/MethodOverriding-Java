 class Animals {
   void sound (){
    System.out.println("Animals makes a sound");
   }
} 
   class Dog extends Animals{
    void sound(){
        System.out.println("Dog barks");
    }
   }
   public class Animal{
   public static void main(String[] args) {
    Animals a;
    a=new Dog();
    a.sound();
   }
}
