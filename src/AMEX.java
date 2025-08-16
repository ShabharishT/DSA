
// 1 to n array
// {3,3,3,4,5}
// min element which is missing
// if none return -1
// not sorted

// {5, 3, 4, 3, 3} arr[arr[i - 1]] => 3 i = 1
//                 arr[arr[i - 1]] => 3 i = 2
// 1 -> 5
// 2 -> 3
// count
// { 5, 4, 3, 2, 1}

// {5, 3, 4, 3, 3}
// arr[5] => 3
// arr[3] => 4
//           3
//           3
//           5

// sum of n -> 15
// sum of input arr -> 18
// diff -> 3
// 3 to 1

// {5, 3, -4, -3, -3}
// > 0 => return 1

public class AMEX {

    // 1. Map O(n)
    // 1 to n --> values 0
    // input -> increment map, if not 0
    // iterate Map -> return value as 0, immediately return minimal element

    // 2. Sort array
    // O(nlogn)
    // 1 to n
    // count keep incrementing
    // return

    // 3. XOR 1 to n result1
    // XOR arr element result2
    // XOR result1 and result2

    // 1 to n
    // 5 -> 1
    // 3 -> 2
    // 4 -> 3

    // 5  3  4  3  3

    // 1, 2, 3, 4, 5

    // 1, 2 ,3, 4, 4

    // traverse through input
    // 1 is available in the arr --> return
    // 2 is available
    // 3

    // Quadratic -> n2




    // sorted array int
    // sum


    // {2, 3, 5, 7, 8}
    // k = 11
    // pair 3 and 8
    // no multiple pair

    public static void main(String[] args) {

        int arr[] = {2, 3, 5, 7, 8};
        int left = 0, right = arr.length - 1;
        int k = 11;

        while (left < right) {
            int sum = arr[left] + arr[right];

            if (sum == k) {
                System.out.println("sum to k are " + left + " " + right);
                break;
            }
            else if (sum < k) {
                left++;
            }
            else {
                right--;
            }
        }

        Node l1 = new Node(2);
        l1.next = new Node(4);
        l1.next.next = new Node(5);
        l1.next.next.next = new Node(7);

        Node l2 = new Node(1);
        l2.next = new Node(3);
        l2.next.next = new Node(6);
        l2.next.next.next = new Node(4);
        l2.next.next.next.next = new Node(5);
        l2.next.next.next.next.next = new Node(7);

        Node res = merge_sort(l2);

        while (res != null) {
            System.out.print(res.val + " ");
            res = res.next;
        }
    }

    // Sort linked list

    // iterate the linked list - elements - put into an Array
    // Sort the array
    // Form a new linked list out of the sorted array
    // nlogn + n + n = nlogn
    // n

    // PriorityQueue
    // nlogn
    // n

    // Merge sort
    // nlogn
    // 1

    static class Node {
        Node next;
        int val;

        Node (int val) {
            this.val = val;
        }
    }

    static Node merge(Node l1, Node l2) {
        Node res = null;
        Node resHead = null;

        // 1 4
        // 2 5 6

        // 1 2 4 5

        while (l1 != null && l2 != null) {

            if (l1.val < l2.val) {

                if (res == null) {
                    res = l1;
                    resHead = res;
                }
                else {
                    res.next = l1;
                    res = res.next;
                }
                l1  = l1.next;
            }
            else {
                if (res == null) {
                    res = l2;
                    resHead = res;
                }
                else {
                    res.next = l2;
                    res = res.next;
                }
                l2  = l2.next;
            }
        }

        while (l1 != null) {
            res.next = l1;
            res = res.next;
            l1 = l1.next;
        }

        while (l2 != null) {
            res.next = l2;
            res = res.next;
            l2 = l2.next;
        }

        return resHead;
    }

    static Node merge_sort(Node head)
    {
        if(head == null || head.next == null)
            return head;

        Node middle = getMiddle(head);      //get the middle of the list
        Node left_head = head;
        Node right_head = middle.next;
        middle.next = null;             //split the list into two halfs

        return merge(merge_sort(left_head), merge_sort(right_head));  //recurse on that
    }

    static Node getMiddle(Node head)
    {
        if(head == null)
            return head;

        Node slow = head, fast = head;

        while(fast.next != null && fast.next.next != null)
        {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }

}
