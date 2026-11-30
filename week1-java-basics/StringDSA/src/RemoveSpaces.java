public class RemoveSpaces {
    static void main(String...args){
        String input = "Java Programming Language";
        StringBuilder str = new StringBuilder();
        for (int i = 0; i <= input.length()-1 ; i++ ){
            char ch = input.charAt(i);
            if (ch != ' ' ){
                str.append(ch);
            }
        }
        System.out.println(str);
    }
}
