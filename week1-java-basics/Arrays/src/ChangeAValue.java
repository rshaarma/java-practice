import java.util.Arrays;

public class ChangeAValue {
    static void main(String...args){
        int[] numbers = {10, 20, 30, 40, 50};

        for (int i = 0; i < numbers.length; i++){
            if (numbers[i] == 30){
                numbers[i] = 100;
            }
        }
        System.out.println(Arrays.toString(numbers));
    }
}
