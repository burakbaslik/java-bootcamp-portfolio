package WeekOne.PartFour.CalculatorFunctionalInterface;

public class Calculator {

    public void calculate(int n1, int n2){
        System.out.println("-------------");
        int result = n1+n2;
        System.out.println("Sonuç: " + result);
        System.out.println("-------------");

    }

    private int process(int n1,int n2, Operation op){
        return switch (op){
            case SUM -> n1+n2;
            case MULTIPLY -> n1*n2;
            default -> throw new RuntimeException("Girin");
        };
    }
}
