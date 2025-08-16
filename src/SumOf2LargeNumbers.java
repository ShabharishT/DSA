public class SumOf2LargeNumbers {

    public static void main(String[] args) {
        String s1 = "7777555511111111";
        String s2 = "3332222221111";

        String result = sum(s1, s2);

        System.out.println("Sum of 2 large numbers is " + result);
    }

    private static String sum (String s1, String s2) {

        String reversedS1 = reverse(s1);
        String reversedS2 = reverse(s2);

        String result;

        if (reversedS1.length() > reversedS2.length()) {
            String temp = reversedS1;
            reversedS1 = reversedS2;
            reversedS2 = temp;
        }

        result = addLargeNumbers(reversedS1, reversedS2);

        return result;
    }

    private static String reverse (String str) {

        char [] ch = str.toCharArray();
        String reverse = "";
        for (int i = ch.length - 1; i >= 0 ; i--) {
            reverse+=ch[i];
        }

        return reverse;
    }

    private static String addLargeNumbers (String s1, String s2) {

        String result = "";
        int carry = 0;
        int n1 = s1.length(), n2 = s2.length();

        for (int i = 0; i<n1; i++) {

            //ASCII character for 0 starts at 48
            int sum = s1.charAt(i) - '0' + s2.charAt(i) - '0' + carry;
            carry = sum/10;
            if (carry > 0)
                sum = sum % 10;
            result+=sum;
        }

        for (int i = n1; i<n2; i++) {
            int sum = s2.charAt(i) - '0' + carry;
            carry = sum/10;
            if (carry > 0)
                sum = sum % 10;
            result+=sum;
        }

        if (carry!=0) {
            result+=carry;
        }

        return reverse(result);
    }
}
