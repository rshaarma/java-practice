public class FindIndex {
    static void main(String...args){
        int[] numbers = {12, 24, 36, 48, 60};
        int num = 48;

        for (int i = 0; i < numbers.length; i++){
            if (numbers[i] == num){
                int index = i;
                System.out.println(index);
            }
        }
    }
}
