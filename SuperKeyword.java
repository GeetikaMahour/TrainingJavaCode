public class SuperKeyword {
    public static void main(String[] args) {
        Derived obj = new Derived(10,20,30,40);
        obj.display();
    }
    
}
class Base {
    Base(){
        System.out.println("Inside base default constructor");
    }
    Base(int x,int y){
        System.out.println("Inside Base Parameterized constructor");
    }

    void display(){
        System.out.println("Inside Display");
    }
}

class Derived extends Base{
    Derived(){
        System.out.println("Inside derived default constructor");
    }

    Derived(int x,int y,int a,int b){
        super(a,b);
        System.out.println("Inside derived parameterized constructor");
    }

    void display(){
        super.display();
        System.out.println("Inside derived display");
    }
}