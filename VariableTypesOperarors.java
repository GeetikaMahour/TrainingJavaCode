public class VariableTypesOperarors {

    int seats = 40;
    double ticketPrice = 450.0;
    boolean weekend = true;
    String eventName = "Tech career workshop";

    double total = seats * ticketPrice;

    public static void main(String[] args) {
        VariableTypesOperarors variables = new VariableTypesOperarors();
        System.out.println(variables.eventName + " total " + variables.total);
    }
}
