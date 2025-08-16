import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public class WordCount {

    public static void main(String[] args) {
        String str = "By now you must have made your decision about " +
                    "how you would like to implement your singleton. Now let’s see other problems that may arise even in job interviews.\n" +
                    "\n" +
                "Let’s say your application is distributed and " +
                "it frequently serializes objects into the file system, only to read them later when required. " +
                "Please note that de-serialization always creates a new instance. Let’s understand using an example:";

        Map<String, Integer> map = new HashMap<>();
        String[] words = str.split(" ");
        for(String word: words) {
            if(!map.containsKey(word)) {
                map.put(word, 1);
            } else {
                map.put(word, map.get(word) + 1);
            }
        }

        Iterator it = map.entrySet().iterator();
        while(it.hasNext()) {
            System.out.println(it.next());
        }
        System.out.println("---------------");
        Iterator it1 = map.keySet().iterator();
        while(it1.hasNext()) {
            System.out.println(it1.next());
        }
        System.out.println("---------------");
        for(Map.Entry<String, Integer> entry : map.entrySet()) {
            System.out.println(entry.getKey());
            System.out.println(entry.getValue());
        }
     }
}
