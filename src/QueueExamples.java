import java.util.LinkedList;
import java.util.Queue;

public class QueueExamples {

    public static void main(String[] args) {

        System.out.println("Implementing Stack using 2 queues --");

        QueueExamples.StackUsing2Queues obj = new QueueExamples.StackUsing2Queues();
        obj.push(1);
        obj.push(2);
        obj.push(3);
        obj.push(4);
        obj.push(5);

        System.out.println("Expecting LIFO as in a Stack " + obj.pop());
        System.out.println("Expecting LIFO as in a Stack " + obj.pop());
        System.out.println("Expecting LIFO as in a Stack " + obj.pop());

        obj.push(6);

        System.out.println("Expecting LIFO as in a Stack " + obj.pop());
        System.out.println("Expecting LIFO as in a Stack " + obj.pop());
        System.out.println("Expecting LIFO as in a Stack " + obj.pop());

    }

    static class StackUsing2Queues {
        Queue<Integer> q1 = new LinkedList<>();
        Queue<Integer> q2 = new LinkedList<>();

        void push(int data) {
//            if (q1.isEmpty()) {
//                q2.offer(val);
//            } else {
//                q1.offer(val);
//            }
            q1.offer(data);
        }

        // Keep adding elements from one queue to other initially empty queue
        // except the last remaining which is the element to be popped out
        int pop() {

            int size;
            if (q1.isEmpty()) {
                size = q2.size();
                int i = 0;
                while (i < size - 1) {
                    q1.offer(q2.poll());
                    i++;
                }

                return q2.poll();

            } else {
                size = q1.size();
                int i = 0;
                while (i < size - 1) {
                    q2.offer(q1.poll());
                    i++;
                }

                return q1.poll();
            }

//            int x = 0;
//
//            while (!q1.isEmpty()) {
//                if (q1.size() == 1 )
//                    x = q1.poll();
//                else
//                    q2.offer(q1.poll());
//            }
//
//            return x;
        }
    }
}
