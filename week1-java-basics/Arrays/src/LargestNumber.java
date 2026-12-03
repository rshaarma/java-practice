public class LargestNumber {
    static void main(String...args){
        int[] numbers = {56, 23, 78, 4, 19};
        int largest = 0;

        for (int i = 0; i < numbers.length; i++){
            if (numbers[i] > largest){
                largest = numbers[i];
            }
        }
        System.out.println(largest);
    }
}
