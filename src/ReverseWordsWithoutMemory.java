public class ReverseWordsWithoutMemory {
    public static void main(String[] args) {
        String words = "Hey dude!! Helloo";

        String[] split = words.split(" ");
        String res = "";
        for(int i=split.length-1; i>=0; i--) {
            res += split[i] + " ";
        }

        System.out.println("reversed " + res.trim());

        char[] charArray = words.toCharArray();
        String result = "";
        for(int i=charArray.length-1; i>=0; i--) {
            result += charArray[i];
        }

        System.out.println("rev " + result);

    }
}
