import java.util.Scanner;

public class SearchANumber {
    static void main(String...args){
        int[]numbers = {5, 10, 15, 20, 25};
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number : ");
        int num = sc.nextInt();

        for (int i = 0; i < numbers.length; i++){
            if(numbers[i] == num){
                System.out.println("Number Found!");
            }
        }
    }
}
