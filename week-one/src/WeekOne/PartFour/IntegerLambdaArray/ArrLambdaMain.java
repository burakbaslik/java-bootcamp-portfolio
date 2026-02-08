package WeekOne.PartFour.IntegerLambdaArray;

import java.util.function.Function;

public class ArrLambdaMain {

    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5};
        applyOnAllElements(arr, (x) -> x*x*10);
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }
        
    }
    
    private static void applyOnAllElements(int[] arr, Function<Integer, Integer> executor){
        for (int i = 0; i < arr.length; i++) {
            int afterExecution = executor.apply(arr[i]);
            arr[i] =afterExecution;
        }
    }
}
