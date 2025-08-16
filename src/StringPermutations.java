import java.util.Set;
import java.util.TreeSet;

public class StringPermutations {
    static int count = 1;
    static Set<String> set = new TreeSet<>();
    public static void main(String[] args) {
        String input = "sha";
        char[] ch = input.toCharArray();
        stringCombinations(ch, 0);
        int cnt = 1;
        for(String str: set) {
            System.out.println("out " + str + " count " + cnt);
            cnt++;
        }
    }

    static void stringCombinations(char[] ch, int k) {

        if(k == ch.length) {
            String out = "";
            for(char ccc: ch) {
                out+=ccc;
            }
            System.out.println(out + " " + count);
            set.add(out);
            count++;
        }

        for(int i = k; i < ch.length; i++) {

            char temp = ch[i];
            ch[i] = ch[k];
            ch[k] = temp;

            stringCombinations(ch, k+1);

            temp = ch[i];
            ch[i] = ch[k];
            ch[k] = temp;
        }
    }
}
