import java.util.Stack;

public class StackExamples {

    public static void main(String[] args) {

        System.out.println("Compiler - Valid pattern " + isValidSymbolPattern("{[()()]}"));

        System.out.println("Palindrome?? " + checkIfPalindrome("ShabahS"));

        System.out.println("Implementing Queue using 2 stacks --");

        QueueUsing2Stacks onj = new QueueUsing2Stacks();

        onj.offer(1);
        onj.offer(2);
        onj.offer(3);
        onj.offer(4);
        onj.offer(5);

        System.out.println("Expecting FIFO as in a Queue " + onj.poll());
        System.out.println("Expecting FIFO as in a Queue " + onj.poll());
        System.out.println("Expecting FIFO as in a Queue " + onj.poll());

        onj.offer(6);

        System.out.println("Expecting FIFO as in a Queue " + onj.poll());
        System.out.println("Expecting FIFO as in a Queue " + onj.poll());
        onj.offer(7);
        System.out.println("Expecting FIFO as in a Queue " + onj.poll());
        System.out.println("Expecting FIFO as in a Queue " + onj.poll());
    }

    private static boolean isValidSymbolPattern(String str) {
        Stack<Character> stack = new Stack<>();

        if (str == null || str.length() <= 0 ) {
            return false;
        }

        char[] ch = str.toCharArray();

        for(char i: ch) {

            if (i == ')') {
                if (stack.peek() == '(') {
                    stack.pop();
                } else {
                    return false;
                }
            }

            else if (i == '}') {
                if (stack.peek() == '{') {
                    stack.pop();
                } else {
                    return false;
                }
            }

            else if (i == ']') {
                if (stack.peek() == '[') {
                    stack.pop();
                } else {
                    return false;
                }
            }
            else {
                stack.push(i);
            }
        }

        return stack.isEmpty();
    }

    // If we know the middle element
    private static boolean checkIfPalindrome(String str) {
        Stack<Character> stack = new Stack<>();

        char[] ch = str.toCharArray();
        int i = 0;
        while (ch[i] != 'b') {
            stack.push(ch[i]);
            i++;
        }

        i++;

        while (i < ch.length) {

            if (stack.isEmpty())
                return false;

            if (ch[i] != stack.pop()) {
                return false;
            }

            i++;
        }

        return true;
    }

    static class QueueUsing2Stacks {

    static Stack<Integer> stack1 = new Stack<>();
    static Stack<Integer> stack2 = new Stack<>();

          void offer(int data) {
              stack1.push(data);

              // Other way is to -- Twice iterate - A little costly even though O(n)
//              while (!stack2.isEmpty()) {
//                  stack1.push(stack2.pop());
//              }
//
//              stack1.push(val);
//
//              while (!stack1.isEmpty()) {
//                  stack2.push(stack1.pop());
//              }
          }

          int poll() {

             if (stack1.isEmpty() && stack2.isEmpty()) {
                 System.out.println("Queue is empty");
                 System.exit(0);
             }

             if (stack2.isEmpty()) {
                while (!stack1.isEmpty()) {
                    stack2.push(stack1.pop());
                }
             }

             // Other way is to - if we follow the commented approach in offer()
             // return stack2.pop();

             return stack2.pop();
          }
    }
}
