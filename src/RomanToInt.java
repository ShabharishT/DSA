import java.util.HashMap;
import java.util.Map;

class RomanToInt {

    public static void main(String[] args) {
//        Example 4:
//
//        Input: s = "LVIII"
//        Output: 58
//        Explanation: L = 50, V= 5, III = 3.

//        Example 5:
//
//        Input: s = "MCMXCIV"
//        Output: 1994
//        Explanation: M = 1000, CM = 900, XC = 90 and IV = 4.
        System.out.println(romanToInt("MCMXCIV"));
    }
    private static int romanToInt(String s) {

        Map<Character, Integer> map = new HashMap<>();
        map.put('I', 1);
        map.put('V', 5);
        map.put('X', 10);
        map.put('L', 50);
        map.put('C', 100);
        map.put('D', 500);
        map.put('M', 1000);

        int res = 0;

        char[] arr = s.toCharArray();
        for (int i = 0; i < arr.length; i++) {

            switch(arr[i]) {
                case 'I' : res += map.get('I');
                    break;

                case 'V' : if (i>0 && arr[i-1] == 'I') {
                    res += map.get('V') - 2;
                } else {
                    res += map.get('V');
                }
                    break;

                case 'X' : if (i>0 && arr[i-1] == 'I') {
                    res += map.get('X') - 2;
                } else {
                    res += map.get('X');
                }
                    break;

                case 'L' : if (i>0 && arr[i-1] == 'X') {
                    res += map.get('L') - 20;
                } else
                    res += map.get('L');
                    break;

                case 'C' : if (i>0 && arr[i-1] == 'X') {
                    res += map.get('C') - 20;
                } else {
                    res += map.get('C');
                }
                    break;

                case 'D' : if (i>0 && arr[i-1] == 'C') {
                    res += map.get('D') - 200;
                } else
                    res += map.get('D');
                    break;

                case 'M' : if (i>0 && arr[i-1] == 'C') {
                    res += map.get('M') - 200;
                } else
                    res += map.get('M');
                    break;

                default: break;
            }

        }

        return res;
    }
}