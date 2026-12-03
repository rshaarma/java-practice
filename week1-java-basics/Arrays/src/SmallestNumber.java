public class SmallestNumber {
    static void main(String...args){
        int[] numbers = {56, 23, 78, 4, 19};
        int smallest = numbers[0];

        for (int i = 0; i < numbers.length; i++){
            if (numbers[i] < smallest){
                smallest = numbers[i];
            }
        }
        System.out.println(smallest);
    }
}
