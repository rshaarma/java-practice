import java.util.Arrays;

public class ReverseEachWord {
    static void main(String...args){
        String str = "Java is fun";
        StringBuilder sb = new StringBuilder();
        String[] array = str.split(" ");

        for (int i = 0; i < array.length; i++){

            System.out.print(sb.append(array[i]).reverse() + " ");
            sb.setLength(0);
        }
    }
}
