public class MissingNumber {
    static void main(String...args){
        int[] numbers = {12, 100,  24, 33, 55, 48, 60};
        int missingNumber = 100;

        for (int i = 0; i < numbers.length; i++){
            if (numbers[i] == missingNumber){
                System.out.println("Number not found");
            }
        }
    }
}
