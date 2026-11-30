class CountVowels{
    static void main(String...args){
        String str = "Java Programming";
        String array = "aeiou";
        int count = 0;
        for (int i = 0; i <= str.length() - 1; i++){
            if (array.contains("" + str.charAt(i))){
                count++;
            }
        }
        System.out.println(count);
    }
}
