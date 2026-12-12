public class ThisKeyword {
    public static void main(String[] args) {
        Demo obj = new Demo(10,20);
        obj.display();
    }
}

class Demo{
    int a=10;
    int b=20;
      Demo(int a,int b){
        this.a = a;
        this.b = b;

      }

      void display(){
        System.out.println("Value of a c is '+a +' and value of d is :"+b);
      }

}
