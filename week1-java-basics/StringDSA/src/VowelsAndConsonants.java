public class VowelsAndConsonants {
    static void main(String...args){
        String str = "Hello World";
        String vowels = "aeiouAEIOU";
        int countVowels = 0;
        int countConstants = 0;

        for(int i = 0; i <= str.length() - 1; i++){
            char ch = str.charAt(i);
            if(vowels.contains("" + ch)){
                countVowels++;
            }else if(ch != ' '){
                countConstants++;
            }
        }
        System.out.println("Output :" +"\n"+ "Vowels : " + countVowels + "\n" +"Constants : "
        + countConstants);
    }
}
