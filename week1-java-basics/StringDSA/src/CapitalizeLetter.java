public class CapitalizeLetter {
    static void main(String...args){
        String str = "ramesh";

        char ch = str.charAt(0);
        String str2 = ("" + ch).toUpperCase() + str.substring(1);
        System.out.println(str2);
    }
}
