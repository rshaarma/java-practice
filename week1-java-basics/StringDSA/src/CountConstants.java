public class CountConstants {
    static void main(String...args){
        String str = "Java Programming";
        int count = 0;
        String vowels = "aeiouAEIOU";
        for (int i = 0; i <= str.length() - 1; i++){
            char ch = str.charAt(i);
            if(Character.isLetter(ch) && !vowels.contains("" + ch)){
                count++;
            }
        }
        System.out.println(count);
    }
}
