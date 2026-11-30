import java.util.Arrays;

public class SplitWords {
    static void main(String[] args){
        String str = "Java is fun";

        for (int i = 0; i < str.length(); i++){
            char ch = str.charAt(i);

            if (ch == ' '){
                System.out.println();
            }else {
                System.out.print(ch);
            }
        }
    }
}
