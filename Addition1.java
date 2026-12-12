public class Addition1 {
    public static void main(String[] args){
        int sum = 0;
        sum = addition("a: 20,b: 30");

        System.out.println("addition of two number :"+ sum);


    }
    private static int addition(String string) {
        
        throw new UnsupportedOperationException("Unimplemented method 'addition'");
    }
    static int addition(int a, int b){
        return a + b;
    }
    
}
