class Animal{
    void sound(){
        System.out.println("Animal sound");
    }
}

class dog extends Animal{
    @Override 
    void sound(){
        System.out.println("Dog Barks");
    }
}

class Cat extends Animal{
    @Override
    void sound(){
        System.out.println("Cat Meow");
    } 
}
public class Polymorphism {
    public static void main(String[] args) {
        Animal a1 = new dog();
        Animal a2 = new Cat();

        a1.sound();
        a2.sound();
    }
    
}
