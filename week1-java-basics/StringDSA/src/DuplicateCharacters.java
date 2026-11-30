public class DuplicateCharacters {
    static void main(String...args){
        String str = "Programming";

        for (int i = 0; i <= str.length() - 1; i++){
            char ch = str.charAt(i);
            String str2 = str.substring(i + 1);

            if (str2.contains("" + ch)){
                System.out.println(ch);
            }
        }
    }
}
