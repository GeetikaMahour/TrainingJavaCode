public class Hierarchical {
    public static void main(String[] args) {
        
    }
    void describe(){
        System.out.println("I am a shape");
    }
}

class Rectangle extends Hierarchical {
    void drawRectangle(){
        System.out.println("Drawing rectangle");
    }
}

class Circle extends Hierarchical {
    void drawCircle(){
        System.out.println("Drawing Circle");
    }
}