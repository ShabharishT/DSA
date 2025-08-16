import java.util.Stack;

public class ValidParantheses {

    public static void main(String[] args) {
        System.out.println(isValid("([{}])"));
    }

    private static boolean isValid(String s) {

        char [] ch = s.toCharArray();

        if ((ch.length % 2) != 0)
            return false;

        Stack<Character> stack = new Stack<>();

        for (char i: ch) {

            if (i == '}') {
                char ch1 = stack.pop();
                if (ch1 != '{')
                    return false;

            } else if (i == ']') {
                char ch1 = stack.pop();
                if (ch1 != '[')
                    return false;

            } else if (i == ')') {
                char ch1 = stack.pop();
                if (ch1 != '(')
                    return false;

            } else {
                stack.push(i);
            }
        }
        return true;
    }
}
