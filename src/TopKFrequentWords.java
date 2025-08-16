import java.util.*;
import java.util.ArrayList;

public class TopKFrequentWords {

    public static void main(String[] args) {
        String[] words = {"i", "love", "leetcode", "i", "love", "coding"};
        List<String> stringList = topKFrequent(words, 2);

        for (String str: stringList) {
            System.out.println(str);
        }

        // Double cannot be promoted whereas int can be promoted
        // to float, long or double
        new Derived().method(10);

    }

    public static List<String> topKFrequent(String[] words, int k) {
//        Arrays.sort(words);

        Map<String,Integer> map = new TreeMap<>();

        for (String word: words) {

            if(map.containsKey(word)) {
                map.put(word, map.get(word) + 1);
            } else {
                map.put(word, 1);
            }
        }

        List<String> result = new ArrayList<>();
        for(Map.Entry<String,Integer> entry: map.entrySet()) {
            if(entry.getValue() >= k) {
                result.add(entry.getKey());
            }
        }

        return result;
    }

}

class Base
{
    void method(int a)
    {
        System.out.println("Base class method called with integer a = "+a);
    }

    void method(double d)
    {
        System.out.println("Base class method called with double d ="+d);
    }
}

class Derived extends Base
{
    @Override
    void method(double d)
    {
        System.out.println("Derived class method called with double d ="+d);
    }
}