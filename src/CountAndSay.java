public class CountAndSay {

    public static void main(String[] args) {
        System.out.println("Count and say value " + countAndSay(4));
    }

    private static String countAndSay (int n) {

        if (n == 1) return "1";
        if (n == 2) return "11";

        String res = "11";

        for (int i = 3; i <= n; i++) {
            // In below for loop, previous
            // character is processed in
            // current iteration. That is
            // why a dummy character is
            // added to make sure that loop
            // runs one extra iteration.
            res+="$";
            char[] arr = res.toCharArray();
            int count = 1;
            String temp = "";

            for (int j = 1; j < res.length(); j++) {

                if (arr[j] != arr[j-1]) {

                    temp+= count;
                    temp+= arr[j-1];

                    count = 1; //reset count
                }
                else {
                    count ++;
                }
            }

            res = temp;

            System.out.println("Count " + n + " " + res);
        }

        return res;
    }

}
