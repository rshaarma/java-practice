public class RepeatNumber {
    static void main(String...args){
        int[] numbers = {5, 10, 5, 23, 5, 55, 89};
        int repeatedNumber = 5;
        int count = 0;

        for (int i = 0; i < numbers.length; i++){
            if (numbers[i] == repeatedNumber){
                count++;
            }
        }
        System.out.println(count);
    }
}
