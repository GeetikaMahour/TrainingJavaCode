//Use a static block to initialize a configuration message
public class StaticBlock {
    private static String configMessage;

    static {
        configMessage = "Application configuration loaded successfully";
    }

    public static void main(String[] args) {
        System.out.println(configMessage);
    }
}
