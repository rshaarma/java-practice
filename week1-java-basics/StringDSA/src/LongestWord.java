import java.util.Arrays;

public class LongestWord {
    static void main(String...args){
        String str = "Java is a powerful language";
        String[] array = str.split(" ");
        String longest = "";
        for (int i = 0; i <= array.length - 1; i++){
            if (array[i].length() > longest.length()){
                longest = array[i];
            }
        }
        System.out.println(longest);
    }
}
