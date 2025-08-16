import java.util.*;
import java.util.ArrayList;

/**
 * Created by shabt on 02/12/16.
 */
public class StringExamples {
    public static void main(String[] args) {
        A a = new A();
        a.onlyForTest();

        String s = "ss";
        String s1 = new String("ss");
        String s2 = "ss";
        String s3 = new String("ss");
        if(s == s1) // false
            System.out.println("asdasd");
        if(s2 == s1) // false
            System.out.println("asdaasdasd");
        if(s == s2) // true
            System.out.println("asdasasdfsdfssfsfsadfsadfd");
        if(s1 == s3) // false
            System.out.println("hdsdasasdasdas");
        if(s1.equals(s3)) // true
            System.out.println("fgkdfmgkdfmkdfmgkdfgdfg");
        s3 = s.intern();
        if(s3 == s) // true
            System.out.println("equs");

        // ----------------------------------------------------------------------------

        System.out.println("Find if 2 strings are anagrams " + findIf2StringsAreAnagrams("abc", "cab"));

        System.out.println("Find if 2 strings are anagrams in constant space " + findIf2StringsAreAnagramsInConstantSpace("shab", "bash"));

        System.out.println("Find minimun number of steps to make 2 strings anagrams " + findMinimumInputRequiredToMake2StringsAnagram("shab", "ashh"));

        System.out.println("Find if 2 numbers are anagrams in constant space " + findIf2NumbersAreAnagrams(123, 213));

        System.out.println("Shuffle string " + shuffleString("codeleet", new int[]{4,5,6,7,0,2,1,3}));

        System.out.println(deCompressString("10[a]"));

        System.out.println(deCompressString("3[abc]4[ab]c"));

        System.out.println("Remove adjacent duplicates " + removingAdjacentDuplicates("abbaca".toCharArray()));

        System.out.println("Multiply fractions " + multiplyFractions("6/5", "4/10"));

        maxNumberOf1(new int[]{1, 0, 0, 1, 1, 0, 1, 0, 1, 1, 1, 0}, 2);

        flip("001");

        String inputData = "5 \n" +
                           "1 2 2 3 1";

        System.out.println( "MaxContiguousElement " + maxContiguousElement(inputData));

        reverse("Shab");

        System.out.println("Last occurence of a character in "  + findLastOccurrenceOfACharacter("Shhaab", 'a'));

        System.out.println("No 3 consecutive characters in the processed string " + no3ConsecutiveCharacters("a?b?aa"));

        System.out.println(smallestBalancedFragmentString("azABaabza"));

        List<String> combinations = allCombinations("abc");
        for(String str : combinations) {
            System.out.print(str + " ");
        }
        System.out.println();

        System.out.println("Second most used alphabet " + secondMostUsedAlphabet("Paleontologist", 2));

        System.out.println(funnyString("acxz"));

    }

    private static boolean findIf2StringsAreAnagrams(String s1, String s2) {

        if (s1.length() != s2.length())
            return false;

        char char1[] = s1.toCharArray();
        Arrays.sort(char1);

        char char2[] = s2.toCharArray();
        Arrays.sort(char2);

        for (int i = 0; i < char1.length; i++) {
            if (char1[i] != char2[i])
                return false;
        }

        return true;
    }

    private static boolean findIf2StringsAreAnagramsInConstantSpace(String s1, String s2) {

        if (s1.length() != s2.length())
            return false;

        int sum1 = 0, sum2 = 0;

        for (int i = 0; i < s1.length(); i++){
            sum1 += s1.charAt(i);
        }

        for (int j = 0; j < s2.length(); j++) {
            sum2 += s2.charAt(j);
        }

        return sum1 == sum2;
    }

    private static int findMinimumInputRequiredToMake2StringsAnagram(String s, String t) {

        if (s.length() != t.length())
            return 0;

        int count = 0;

        char ch1[] = s.toCharArray();
        char ch2[] = t.toCharArray();

        Arrays.sort(ch1);
        Arrays.sort(ch2);

        for (int i = 0; i < ch1.length; i++) {
            if (ch1[i] != ch2[i]) {
                count++;
            }
        }

        return count;
    }

    private static boolean findIf2NumbersAreAnagrams(int n1, int n2) {
        String s1 = String.valueOf(n1);
        String s2 = String.valueOf(n2);

        return findIf2StringsAreAnagramsInConstantSpace(s1, s2);
    }

    //Given a string s and an integer array indices of the same length.
    //
    //The string s will be shuffled such that the character at the ith position moves to indices[i] in the shuffled string.
    //
    //Return the shuffled string.
    //
    // Input: s = "codeleet", indices = [4,5,6,7,0,2,1,3]
    // Output: "leetcode"

    // for (int i = 0; i < arr.length; i++) {
    //   res += input[arr[i]];  // leetcode
    // }

    private static String shuffleString(String s, int[] indices) {

        if (s == null || indices == null || indices.length == 0 || indices.length != s.length())
            return null;

        char[] charArray = new char[s.length()];
        for (int i = 0; i < indices.length; i++) {
//            int op = indices[i];
//            charArray[op] = s.charAt(i);
            charArray[i] = s.charAt(indices[i]);
        }
// Can't use a string as indexes could be jumbled --> in this case it will be leetcdoe
//        String res = "";
//
//        for (int i = 0; i < indices.length; i++) {
//            res += s.charAt(indices[i]);
//        }

        return new String(charArray);
    }

    //In this exercise, you're going to decompress a compressed string.
    //
    //Your input is a compressed string of the format number[string] and the decompressed output form should be the string written number times. For example:
    //
    //The input
    //
    //3[abc]4[ab]c
    //
    //Would output as
    //
    //abcabcabcababababc

    //Number can have more than one digit. For example, 10[a] is allowed, and just means aaaaaaaaaa

    // One repetition can occur inside another. For example, 2[3[a]b] decompresses into aaabaaab
    private static String deCompressString(String str) {
        char[] charArray = str.toCharArray();
        String input = "", printStr = "", result = "";
        Stack<Character> s = new Stack<>();
        Map<Integer, String> map = new LinkedHashMap<>();

        for (char ch : charArray) {

            if ( ch - '0' >= 0 && ch - '0' <=9) {
                input += ch;
            }
            else if (ch == '[') {
                s.push(ch);
            }
            else if (ch == ']') {
                s.pop();
                map.put(Integer.parseInt(input), printStr);
                input = "";
                printStr = "";
            }
            else if(!s.isEmpty() && s.peek() == '[') {
                printStr += ch;
            }
            else {
                printStr += ch;
            }
        }

        if (printStr != "")
            map.put(1, printStr);

        for(Map.Entry<Integer, String> entry: map.entrySet()) {
            for (int i = 0; i < entry.getKey(); i++) {
                result += entry.getValue();
            }
        }

        return result;
    }

    private static void reverseString(char[] s) {
        if (s == null)
            return;

        int first = 0, last = s.length - 1;
        while (first < last) {

            char temp = s[first];
            s[first] = s[last];
            s[last] = temp;

            first++;
            last--;
        }
    }

    // ABCCBCBA
    // abbaca
    private static String removingAdjacentDuplicates(char ch[]) {
        // Using Stack took 23ms whereas Deque took 150ms in Leetcode
        StringBuilder result = new StringBuilder();
        Stack<Character> stack = new Stack<>();
        stack.push(ch[0]);

        for (int i = 1; i < ch.length; i++) {

            if (!stack.isEmpty() && ch[i] == stack.peek()) {
                stack.pop();
            }
            else {
                stack.push(ch[i]);
            }
        }

        while(!stack.isEmpty()) {
            result.append(stack.pop());
        }

        return result.reverse().toString();

        // Can be done using a Deque too
//        String result = "";
//        Deque<Character> deque = new LinkedList<>();
//        deque.offer(ch[0]);
//
//        for (int i = 1; i < ch.length; i++) {
//
//            if (!deque.isEmpty() && ch[i] == deque.peekLast()) {
//                deque.pollLast();
//            } else {
//                deque.offer(ch[i]);
//            }
//        }
//
//        while(!deque.isEmpty()) {
//            result+= deque.poll();
//        }
//
//        return result;
    }

    private static String multiplyFractions(String a, String b) {

        String fraction1[] = a.split("/");
        String fraction2[] = b.split("/");

        int n1 = Integer.parseInt(fraction1[0]), d1 = Integer.parseInt(fraction1[1]),
            n2 = Integer.parseInt(fraction2[0]), d2 = Integer.parseInt(fraction2[1]);

        int num = n1 * n2;
        int den = d1 * d2;

        int gcf = GCF(den);

        while(!(canBeDivisible(num, gcf) && canBeDivisible(den, gcf))) {
            gcf--;
        }

        boolean done = false;
        while (!done) {

            num = num/gcf;
            den = den/gcf;

            if (!(num % gcf == 0 && den % gcf == 0))
                done = true;
        }

        return num + "/" + den;
    }

    private static int GCF(int numb) {

        int res = 0;

        for (int i = numb/2; i > 1; i--) {

            if (numb % i == 0) {
                res = i;
            }
        }
        return res;
    }

    private static boolean canBeDivisible(int numb, int div) {
        return numb % div == 0;
    }


    // Sliding window technique
    //Given a binary array and an integer m, find the position of zeroes flipping which creates maximum number of consecutive 1’s in array.
    //
    //Examples :
    //
    //Input:   arr[] = {1, 0, 0, 1, 1, 0, 1, 0, 1, 1, 1}
    //         m = 2
    //Output:  5 7
    //We are allowed to flip maximum 2 zeroes. If we flip
    //arr[5] and arr[7], we get 8 consecutive 1's which is
    //maximum possible under given constraints

    // A Simple Solution is to consider every subarray by running two loops. For every subarray,
    // count number of zeroes in it. Return the maximum size subarray with m or less zeroes. Time Complexity of this smallestBalancedFragmentString is O(n2).

    private static void maxNumberOf1(int[] arr, int m) {
        int wL = 0, wR = 0;
        int bestL = 0, bestR = 0, bestWindow = 0;
        int zeroCount = 0;

        while (wR < arr.length) {

            if (zeroCount <= m) {
                if (arr[wR] == 0)
                    zeroCount++;
                wR++;
            }

            if (zeroCount > m) {
                if (arr[wL] == 0)
                    zeroCount--;
                wL++;
            }

            int curr_best = wR - wL;

            if (curr_best > bestWindow) {
                bestWindow = curr_best;
                bestL = wL;
                bestR = wR;
            }

        }

        System.out.println("Indexes which could be flipped for max consecutive 1's");
        for (int i = bestL; i < bestR; i++) {
            if (arr[i] == 0)
                System.out.print(i + " ");
        }
        System.out.println();
        System.out.print("Best window with consecutive 1's " + bestWindow);
    }

    // You are given a binary string(i.e. with characters 0 and 1) S consisting of characters S1, S2, …, SN.
    // In a single operation, you can choose two indices L and R such that 1 ≤ L ≤ R ≤ N and flip the characters SL, SL+1, …, SR.
    // By flipping, we mean change character 0 to 1 and vice-versa.
    //
    // Your aim is to perform ATMOST one operation such that in final string number of 1s is maximised.
    // If you don’t want to perform the operation, return an empty array.
    // Else, return an array consisting of two elements denoting L and R.
    // If there are multiple solutions, return the lexicographically smallest pair of L and R.
    //
    //Notes:
    //
    //Pair (a, b) is lexicographically smaller than pair (c, d) if a < c or, if a == c and b < d.
    //For example,
    //
    //S = 010
    //
    //Pair of [L, R] | Final string
    //_______________|_____________
    //[1 1]          | 110
    //[1 2]          | 100
    //[1 3]          | 101
    //[2 2]          | 000
    //[2 3]          | 001
    //
    //We see that two pairs [1, 1] and [1, 3] give same number of 1s in final string. So, we return [1, 1].

    private static void flip(String str) {

        // Kadane algorithm
        int gain[] = new int[str.length()];
        for (int i = 0; i< str.length(); i++) {
            gain[i] = (str.charAt(i) == '1') ? -1 : 1;
        }

        int bestL = 0, bestR = str.length() - 1;
        int maxSum = 0, curSum = 0, currL = 0, currR = 0;

        for (int i =  0; i < gain.length; i++) {
            // 001 => 11-1
            // 0 + 1 = 1 curSum = 1 curR = 0 curL = 0; maxSum = 1, bestL = 0 bestR = 0
            // 1 + 1 = 2 curSum = 2 curR = 1 curL = 0; maxSum = 2, bestL = 0 bestR = 1
            // 2 - 1 = 1 curSum = 1 curR = 2 curL = 0;

            if (curSum + gain[i] >= 0) {
                curSum += gain[i];
                currR = i;
            }
            else {
                curSum = 0;
                currL = i + 1;
            }
            if (curSum > maxSum) {
                maxSum = curSum;
                bestL = currL;
                bestR = currR;
            }
        }

        // n2 approach (n3)
//        for (int i = 0; i < str.length() - 1; i++) {
//
//            String temp = str;
//            char[] tempArray = temp.toCharArray();
//
//            for (int j = i; j < tempArray.length; j++) {
//
//                char leftArray = tempArray[i];
//                char rightArray = tempArray[j];
//
//                if (i != j) {
//                    tempArray[i] = tempArray[i] == '0' ? '1' : '0';
//                    tempArray[j] = tempArray[j] == '0' ? '1' : '0';
//                }
//
//                int count = countOnes(tempArray);
//
//                if (count > onesCount) {
//                    onesCount = count;
//                    bestL = i;
//                    bestR = j;
//                }
//
//                tempArray[i] = leftArray;
//                tempArray[j] = rightArray;
//            }
//        }
        System.out.println();
        System.out.println("1 is maximised at indices " + (bestL + 1) + " " + (bestR + 1));
    }

    private static int countOnes(char arr[]) {
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == '1') {
                count++;
            }
        }
        return count;
    }

    // to print max contiguous occurring elements
    public static String maxContiguousElement(String inputData) {
        // Use this function to write your smallestBalancedFragmentString;
        String split[] = inputData.split("\n");

        String arrayString = split[1];

        String arrStr[] = arrayString.split( " ");

        int arr[] = new int[arrStr.length];

        for (int i = 0; i < arr.length; i++) {
            arr[i] = Integer.parseInt(arrStr[i]);
        }

        int maxElem = 0, maxCount = 1, count = 1;

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] == arr[i - 1]) {
                count++;
                if (count > maxCount) {
                    maxCount = count;
                    maxElem = arr[i];
                }
            } else {
                count = 1;
            }
        }

        return String.valueOf(maxElem);
    }

    private static void reverse(String str) {
        if (str == null || str.length() <= 1) {
            System.out.println(str);
        } else {
            System.out.print(str.charAt(str.length() - 1)); // CBA
            reverse(str.substring(0, str.length() - 1)); // AB A
        }
    }

    private static int findLastOccurrenceOfACharacter(String str, char ch) {

        if (str.charAt(str.length() - 1) == ch)
            return str.length() - 1;

        if (str.length() <= 1)
            return -1;

        return findLastOccurrenceOfACharacter(str.substring(0, str.length() - 1), ch);
    }

    private static List<String> allCombinations(String S) {
        List<String> list = new ArrayList<>();

        for (int i = 0; i < S.length(); i++) {
            for (int j = i + 1; j <= S.length(); j++) {
                list.add(S.substring(i, j));
            }
        }

        return list;
    }

    // S1="ABCDEF"; S2 ="123456" S3="12ABCD34E5F6"
    // S3 must contain all characters from S1 and S2 in that order
    private static boolean validStringWithOrder (String s1, String s2, String s3) {

        int i = 0, j = 0;

        for (int a = 0; a < s3.length(); a++) {

            if (s3.charAt(a) == s1.charAt(i)) {
                i++;
            }
            else if (s3.charAt(a) == s2.charAt(j)) {
                j++;
            }
            else {
                return false;
            }
        }

        return true;
    }

    private static String no3ConsecutiveCharacters(String S) {
        // write your code in Java SE 8
        List<String> list = new ArrayList<>();
        list.add("aa");
        list.add("ab");
        list.add("bb");
        list.add("ba");

        for (String chars : list) {
            String out = replaceCharacters(S.toCharArray(), chars);
            int count = 1;
            for (int i = 1; i < out.length(); i++) {
                if (out.charAt(i) == out.charAt(i-1)) {
                    count++;
                } else {
                    count = 1;
                }

                if (count >= 3) {
                    break;
                }
            }

            if (count < 3) {
                return out;
            }
        }
        return null;
    }

    private static String replaceCharacters(char[] ch, String chars) {

        int k = 0;
        for (int i = 0; i < ch.length; i++) {
            if(ch[i] == '?') {
                ch[i] = chars.charAt(k);
                k++;
            }
        }
        return new String(ch);
    }

    // "azABaabza" here Abaab is the smallest balanced string
    // It has characters both in uppercase and lowercase.
    // returns the length of smallest balanced string
    private static int smallestBalancedFragmentString(String S) {
        // write your code in Java SE 8

        List<String> list = new ArrayList<>();

        for (int i = 0; i < S.length(); i++) {
            for (int j = i + 2; j <= S.length(); j++) {
                list.add(S.substring(i, j));
            }
        }

        int minCount = Integer.MAX_VALUE;
        for (int i = 0; i < list.size(); i++) {
            String str = list.get(i);
            Set<Character> set = new HashSet<>();
            int min = 0;

            for (int j = 0; j < str.length(); j++) {
                set.add(str.charAt(j));
            }

            boolean flag = true;
            for (int k = 0; k < str.length(); k++) {
                char ch = str.charAt(k);
                if(!(Character.isLowerCase(ch) && set.contains(Character.toUpperCase(ch)) ||
                        (Character.isUpperCase(ch) && set.contains(Character.toLowerCase(ch))))) {
                    flag = false;
                }
            }

            if(flag) {
                min = str.length();

                if (min < minCount) {
                    minCount = min;
                }
            }
        }

        return minCount;
    }

    private static char secondMostUsedAlphabet(String str, int k) {

        Map<Character, Integer> map = new HashMap<>();

        for (int i = 0; i < str.length(); i++) {
            if (map.containsKey(str.charAt(i))) {
                map.put(str.charAt(i), map.get(str.charAt(i)) + 1);
            } else {
                map.put(str.charAt(i), 1);
            }
        }

        int firstMost = Integer.MIN_VALUE;
        char firstCh = '\0';

        int secondMost = Integer.MIN_VALUE;
        char secondCh = '\0';

        for (Map.Entry<Character, Integer> entry : map.entrySet()) {
            if (entry.getValue() > firstMost) {
                secondMost = firstMost;
                secondCh = firstCh;

                firstMost = entry.getValue();
                firstCh = entry.getKey();
            }
            else if (entry.getValue() > secondMost && entry.getValue() != firstMost) {
                secondMost = entry.getValue();
                secondCh = entry.getKey();
            }
        }

        return secondCh;
    }

    // Sample Input
    //  aba
    //  10
    // Sample Output
    //  7
    // Explanation
    // The first  letters of the infinite string are abaabaabaa. Because there are 7 a's, we return 7.
    private static long repeatedString(String s, long n) {

        long size = s.length(), repeated = n/size;
        long left = n - (size * repeated);
        int extra = 0;

        int count = 0;
        for(int i = 0; i < size; i++){
            if(s.charAt(i) == 'a'){
                ++count;
            }
        }

        for(int i = 0; i < left; i++){
            if(s.charAt(i) == 'a'){
                ++extra;
            }
        }

        repeated = (repeated * count) + extra;

        return repeated;
    }

    static String funnyString(String s) {
        // Write your code here
        if (s == null || s.equals(""))
            return null;

        StringBuilder rBuilder = new StringBuilder(s); // acxz
        String rev = rBuilder.reverse().toString(); // zxca

        int orig[] = new int[s.length()];
        int revA[] = new int[rev.length()];

        for (int i = 0; i < s.length(); i++) {
            orig[i] = s.charAt(i);          // 97 99 120 122
            revA[i] = rev.charAt(i);        // 122 120 99 97
        }

        int diff1[] = new int[orig.length - 1];
        int diff2[] = new int[revA.length - 1];

        int init1 = orig[0]; // 97
        int count1 = 0;
        for (int i = 1; i < orig.length; i++) {
            diff1[count1] = orig[i] - init1; // 99 - 97 = 2; 21; 2
            init1 = orig[i];    // 99 120 122
            count1++;
        }

        int init2 = revA[0]; // 122
        int count2 = 0;
        for (int i = 1; i < revA.length; i++) {
            diff2[count2] = Math.abs(revA[i] - init2); // 2 21 2
            init2 = revA[i];
            count2++;
        }

        return Arrays.equals(diff1, diff2) ? "Funny" : "Not Funny";
    }


}