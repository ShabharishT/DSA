import java.util.*;
import java.util.ArrayList;

public class LinkedListExamples {
    static Node head;

    static class Node implements Cloneable {

        Node next;
        int val;

        Node(int val) {
            this.val = val;
            this.next = null;
        }

        // Cloning supported on a object
        // but not on a static member
        public Object clone() throws
                CloneNotSupportedException
        {
            return super.clone();
        }

    }

    public static void main(String[] args) {

        Node linkedList = new Node(1);
        if (head == null)
            head = linkedList;

        insertAtEnd(2);

        insertAtEnd(3);

        insertAtEnd(4);

        insertAtEnd(6);

        System.out.print("Inserting elements at the end -- ");
        printLinkedList(head);

        System.out.print("Inserting at the beginning -- ");
        insertAtBegin( -1);
        printLinkedList(head);

        Node newNode = linkedList;
        while (newNode != null) {
            if (newNode.val == 4)
                break;
            newNode = newNode.next;
        }

        System.out.print("Inserting after 4 -- ");

        insertAfter(newNode, 5);

        printLinkedList(head);

        System.out.print("Deleting head -- ");
        deleteAtBegin();
        printLinkedList(head);

        System.out.print("Deleting last node -- ");
        deleteAtEnd();
        printLinkedList(head);

        deletingMiddleElement();
        System.out.println("Deleting middle element ");
        printLinkedList(head);

        findingMiddleElement();

        System.out.println("Reversing linked capitalsList");
        reverseLinkedList();
        printLinkedList(head);

        System.out.print("Deleting node 3 -- ");
        deleteNode(4);
        printLinkedList(head);

        System.out.println("Circular linked capitalsList ---");
        convertToACircularLinkedList();
        checkIfCircularLL();

        System.out.println("Inserting at the beginning of a CLL");
        insertAtBeginCLL(-1);
        checkIfCircularLL();

        System.out.println("Adding 2 linked capitalsList numbers");
        Node l1 = new Node(2);
        l1.next = new Node(4);
        l1.next.next = new Node(3);
        Node l2 = new Node(5);
        l2.next = new Node(6);
        l2.next.next = new Node(4);
        l2.next.next.next = new Node(1);
        Node l3 = addTwoNumbers(l1, l2);
        printLinkedList(l3);

        System.out.println("Doubly Linked List ");
        DoublyLinkedList doublyLinkedList = new DoublyLinkedList();
        doublyLinkedList.addNode(1);
        doublyLinkedList.addNode(2);
        doublyLinkedList.addNode(3);
        DoublyLinkedList.Node dllNode = doublyLinkedList.head;

        while (dllNode != null) {
            System.out.println(dllNode.data + " ");
            dllNode = dllNode.next;
        }

        Node l5 = new Node(5);
        l5.next = new Node(6);
        l5.next.next = new Node(4);
        l5.next.next.next = l5.next;

        detectLoop(l5);
        detectLoopUsing2Pointers(l5);
        System.out.println("Starting node of the loop " + findBeginningNodeOfALoop(l5));
        detectAndRemoveLoop(l5);

        Node pair = new Node(5);
        pair.next = new Node(6);
        pair.next.next = new Node(4);
        pair.next.next.next = new Node(1);

        pairwiseSwapElements(pair);

        Node nthNode = new Node(5);
        nthNode.next = new Node(6);
        nthNode.next.next = new Node(4);
        nthNode.next.next.next = new Node(1);

        findNthNodeFromEnd(nthNode, 3);

        rotateLinkedList(nthNode, 2);

        Node binary = new Node(1);
        binary.next = new Node(0);
        binary.next.next = new Node(0);
        binary.next.next.next = new Node(1);
        binary.next.next.next.next = new Node(0);
        binary.next.next.next.next.next = new Node(0);
        binary.next.next.next.next.next.next = new Node(1);
        binary.next.next.next.next.next.next.next = new Node(1);
        binary.next.next.next.next.next.next.next.next = new Node(1);
        binary.next.next.next.next.next.next.next.next.next = new Node(0);
        binary.next.next.next.next.next.next.next.next.next.next = new Node(0);
        binary.next.next.next.next.next.next.next.next.next.next.next = new Node(0);
        binary.next.next.next.next.next.next.next.next.next.next.next.next = new Node(0);
        binary.next.next.next.next.next.next.next.next.next.next.next.next.next = new Node(0);
        binary.next.next.next.next.next.next.next.next.next.next.next.next.next.next = new Node(0);

        // 100100111000000
        // 10100111011000000001

        System.out.println("Convert binary number to integer " + getDecimalValue(binary));

        Node oddEven = new Node(1);
        oddEven.next = new Node(2);
        oddEven.next.next = new Node(3);
        oddEven.next.next.next = new Node(4);
        oddEven.next.next.next.next = new Node(5);

        System.out.println("Segregating odd even nodes (not val but nodes) ");
        Node oddEvenResult = oddEvenList(oddEven);
        printLinkedList(oddEvenResult);

        System.out.println("Sort Linked capitalsList ");
        Node sortList = sortList(oddEvenResult);
        printLinkedList(sortList);


        Node n1 = new Node(1);
        n1.next = new Node(2);
        n1.next.next = new Node(4);

        Node n2 = new Node(1);
        n2.next = new Node(3);
        n2.next.next = new Node(4);

        System.out.println("Merge 2 sorted lists ");
        Node merged = mergeTwoSortedLists(n1, n2);
        printLinkedList(merged);

        Node n3 = new Node(1);
        n3.next = new Node(2);
        n3.next.next = new Node(3);
        n3.next.next.next = new Node(4);

        Node temp = n3;

        Node n4 = new Node(5);
        n4.next = new Node(6);
        n4.next.next = new Node(7);
        n4.next.next.next = new Node(8);

        Node temp1 = n4;

        System.out.println("Merge in between a linked list ");
        Node res = mergeInBetween(n3,2, 3, n4);
        printLinkedList(res);

        n3 = temp;
        n4 = temp1;
        Node res1 = merge(n3, n4, 2, 3);
        printLinkedList(res1);
    }

    private static void printLinkedList(Node node) {

        while (node != null) {
            System.out.print(node.val + " ");
            node = node.next;
        }

        System.out.println();
    }

    /* Inserts a new Node at front of the capitalsList. */
    private static void insertAtBegin (int data) {
        /* 1 & 2: Allocate the Node &
                  Put in the val*/
        Node newNode = new Node(data);

        /* 3. Make next of new Node as head */
        newNode.next = head;

        /* 4. Move the head to point to new Node */
        head = newNode;
    }

    /* Inserts a new node after the given prev_node. */
    private static void insertAfter(Node prev_node, int new_data)
    {
        /* 1. Check if the given Node is null */
        if (prev_node == null)
        {
            System.out.println("The given previous node cannot be null");
            return;
        }

        /* 2 & 3: Allocate the Node &
                  Put in the val*/
        Node new_node = new Node(new_data);

        /* 4. Make next of new Node as next of prev_node */
        new_node.next = prev_node.next;

        /* 5. make next of prev_node as new_node */
        prev_node.next = new_node;
    }

    /* Appends a new node at the end.  This method is
       defined inside LinkedList class shown above */
    private static void insertAtEnd(int new_data)
    {
        /* 1. Allocate the Node &
           2. Put in the val
           3. Set next as null */
        Node new_node = new Node(new_data);

        /* 4. If the Linked List is empty, then make the
              new node as head */
        if (head == null)
        {
            head = new Node(new_data);
            return;
        }

        /* 4. This new node is going to be the last node, so
              make next of it as null */
        new_node.next = null;

        /* 5. Else traverse till the last node */
        Node last = head;
        while (last.next != null)
            last = last.next;

        /* 6. Change the next of last node */
        last.next = new_node;
        return;
    }

    private static void deleteAtBegin() {

        if (head == null) {
            return;
        }

        head = head.next;
    }

    private static void deleteAtEnd() {

        if (head == null)
            return;

        Node last = head;
        Node prev = last;

        while (last != null && last.next != null) {
            prev = last;
            last = last.next;
        }

        prev.next = null;
    }

    private static void deleteNode(int data) {

        if (head == null)
            return;

        Node node = head;
        Node prev = node;

        while (node != null) {

            if (node.val == data)
                break;

            prev = node;
            node = node.next;
        }

        prev.next = node.next;
    }

    // TODO - When head is not provided but only node to be deleted
    private void deleteNode(Node node) {
        Node prev = null;

        while (node != null && node.next != null) {
            prev = node;
            node.val = node.next.val;
            node = node.next;
        }

        prev.next = null;
    }

    private static void convertToACircularLinkedList() {

        if (head != null) {
            Node node = head.next;
            Node prev = node;

            while (node != null) {
                prev = node;
                node = node.next;
            }

            prev.next = head;
        }
    }

    private static void checkIfCircularLL() {

        if (head == null)
            return;

        Node current = head;
        int length = 0;
        do {
            System.out.print(current.val + " ");
            length++;
            current = current.next;
        } while (current != head);

        System.out.println("Length of circular linked capitalsList " + length);
    }

    private static void insertAtBeginCLL(int data) {

        if (head == null) {
            head = new Node(data);
            return;
        }

        Node newNode = new Node(data);
        Node current = head;

        do {
            current = current.next;
        } while (current.next != head);

        newNode.next = head;
        head = newNode;
        current.next = newNode;
    }

    private static void findingMiddleElement() {

        if (head == null)
            return;

        Node current = head;
        Node middle = current;
        boolean flag = true;

        while (current != null) {

            if (!flag) {
                middle = middle.next;
            }

            flag = !flag;
            current = current.next;
        }

        System.out.println("Middle element -- " + middle.val);
    }

    private static void deletingMiddleElement() {

        if (head == null)
            return;

        Node current = head;
        Node middle = current;
        Node prev = middle;
        int count = 1;

        while(current != null) {

            if (count % 2 == 0) {
                prev = middle;
                middle = middle.next;
            }
            current = current.next;
            count++;
        }

        prev.next = middle.next;
    }

    private static void reverseLinkedList() {

        Node current = head;
        Node prev = null;
        Node next;
                    // 1 --> 2 --> 3 -----> 1 <-- 2 <-- 3
        while (current != null) {
            next = current.next; // Store next
            current.next = prev; // Current's next to point to prev
            prev = current;      // Store current as prev
            current = next;      // Current to point to next to continue the loop
        }
        head = prev;
    }

    private static Node addTwoNumbers(Node l1, Node l2) {
        l1 = reverse(l1);
        l2 = reverse(l2);

        int sum = sum(val(l1), val(l2));

        return constructLinkedList(sum);

    }

    private static Node reverse(Node node) {
        Node prev = null;
        Node next;
        while (node != null) {
            next = node.next;
            node.next = prev;
            prev = node;
            node = next;
        }
        return prev;
    }

    private static String val(Node l1) {
        StringBuilder sb = new StringBuilder();
        while(l1 != null) {
            sb.append(l1.val);
            l1 = l1.next;
        }
        return sb.toString();
    }

    private static int sum(String s1, String s2) {
        return Integer.parseInt(s1) + Integer.parseInt(s2);
    }

    private static Node constructLinkedList(int num) {
        Node head = null;
        Node tail = null;
        Node res = null;
        while (num > 0) {
            int n = num % 10;
            if (head == null) {
                head = new Node(n);
                res = head;
            }
            else {
                //tail = new Node(n);
                head.next = new Node(n);
                head = head.next;
            }
// If in case wants reversed val
//            else {
//                tail = new Node(n);
//                tail.next = head;
//                head = tail;
//            }
            num = num/10;
        }
        return res;

        // -> 2 -> 3 ->

        /*  next = current.next;
            current.next = prev;
            prev = current;
         *  current = next;
         *
         */
//        Node current = null;
//        while (num > 0) {
//            int n = num % 10;
//            Node newNode = new Node(n);
//
//            if (head == null) {
//                head = newNode;
//                current = head;
//            } else {
//                tail = newNode;
//                head.next = tail;
//                head = head.next;
//            }
//            num = num/10;
//        }
//        return current;
    }

    static class DoublyLinkedList {

        class Node {
            Node prev = null, next = null;
            int data;

            Node(int data) {
                this.data = data;
            }
        }

        Node head, tail = null;

        void addNode(int data) {

            Node newNode = new Node(data);

            if (head == null) {
                head = newNode;
                tail = head;
            } else {
                tail.next = newNode;
                newNode.prev = tail;
                tail = tail.next;
            }
        }
    }

    private static void detectLoop(Node head) {

        if (head == null)
            return;

        Node current = head;
        Node prev = current;
        List<Integer> list = new ArrayList<>();

        while (current!=null) {
            if(!list.contains(current.val)) {
                list.add(current.val);
                prev = current;
                current = current.next;
            } else {
                break;
            }
        }
       System.out.println("Loop detected from node " + prev.val);

        // Or else modify the linked capitalsList val -- not recommended
        //TODO: Instead a flag can be added in the linked List and marked
//        int prevData = 0;
//        while (current != null) {
//            if(current.val != 1000) {
//                prevData = current.val;
//                current.val = 1000;
//                current = current.next;
//            } else {
//                break;
//            }
//        }
//
//        System.out.println("Loop detected from node " + prevData);
    }

    private static void detectAndRemoveLoop(Node head) {

        if (head == null)
            return;

        Node current = head;
        Node prev = current;

        List<Integer> list = new ArrayList<>();

        while (current!=null) {
            if(!list.contains(current.val)) {
                list.add(current.val);
                prev = current;
                current = current.next;
            } else {
                break;
            }
        }
        //Removing loop
        prev.next = null;

        System.out.println("After removing loop");
        printLinkedList(head);
    }

    private static void detectLoopUsing2Pointers(Node head) {

        if (head == null || head.next == null)
            return;

        Node fast = head.next.next,
             slow = head.next;
        int data = -1;

        while (fast != null && fast.next != null) {

            if (fast == slow) {
                break;
            }

            fast = fast.next.next;
            slow = slow.next;
            //prev = slow;
        }

        // This might take more iterations - so not really considered
//        do {
//            if (count % 2 == 0) {
//                second = second.next;
//            }
//            count++;
//            first = first.next;
//        } while (first != null && first != second);

        if (fast == slow)
            data = fast.val;

       // prev.next = null;
        //printLinkedList(head);

        System.out.println("Loop detected using 2 pointers " + data);
    }

    private static int findBeginningNodeOfALoop(Node head) {
        // If capitalsList is empty or has
        // only one node without loop
        if (head == null || head.next == null)
            return -1;

        Node slow = head, fast = head;

        // Move slow and fast 1
        // and 2 steps ahead
        // respectively.
        slow = slow.next;
        fast = fast.next.next;

        // Search for loop using
        // slow and fast pointers
        while (fast != null &&
                fast.next != null)
        {
            if (slow == fast) {
                System.out.println("Loop at " + slow.val);
                break;
            }
            slow = slow.next;
            fast = fast.next.next;
        }

        // If loop does not exist
        if (slow != fast)
            return -1;

        // If loop exists. Start slow from
        // head and fast from meeting point.
        slow = head;
        while (slow != fast)
        {
            slow = slow.next;
            fast = fast.next;
        }

        return slow.val;
    }

    private static void pairwiseSwapElements(Node head) {

        Node current = head;

        while (current!= null && current.next != null) {

            int temp = current.val;
            current.val = current.next.val;
            current.next.val = temp;

            current = current.next.next;
        }
        printLinkedList(head);
    }

    // You are given the head of a linked list, and an integer k.
    //
    // Return the head of the linked list after swapping the values of the kth node from the beginning and the kth node from the end (the list is 1-indexed).

    // Input: head = [1,2,3,4,5], k = 2
    // Output: [1,4,3,2,5]
    public Node swapNodes(Node head, int k) {

        if ( head == null)
            return null;

        int length = 0;
        int startData = 0, endData = 0;
        Node current = head;

        while (current != null) {
            length++;
            if (length == k) {
                startData = current.val;
            }
            current = current.next;
        }

        current = head;

        for (int i = 0; i < (length - k); i++) {
            current = current.next;
        }

        endData = current.val;

        current = head;

        int count = 0;
        while (current != null) {
            count++;

            if (count == k) {
                current.val = endData;
            }

            if (count == (length - k) + 1) {
                current.val = startData;
            }

            current = current.next;
        }

        return head;
    }

    private static void findNthNodeFromEnd(Node head, int n) {
       // Can use a Stack
        int length = 0;
        Node current = head;

        while (current != null) {
            length++;               // 1 2 3 4
            current = current.next;
        }

        if (n > length) {
            System.out.println("Invalid index");
            return;
        }

        current = head;

        if (length - n == 0) {
            head = head.next;  // Corner cases when nth element and length are same
        } else {
            for (int i = 0; i < length - n; i++) {
                current = current.next;
            }
        }

        System.out.println("Nth node from end " + current.val);
    }

    private static void rotateLinkedList(Node head, int n) {
        // Create a circular linked list
        // Start iterating from head to n
        // On getting the count point next to head
        // Next must be null
        Node current = head;

        if (current == null)
            return;

        while (current.next != null) {
            current = current.next;
        }

        current.next = head;

        Node temp = head;   // 5 6 4 1
        int count = 1;
        while (temp != null) {
            if (count == n) {
                break;
            }
            count++;
            temp = temp.next;
        }

        head = temp.next;
        temp.next = null;

        printLinkedList(head);
    }

    // 101 in binary to 5 in decimal
    private static int getDecimalValue(Node head) {

        if (head == null)
            return 0;

        String strValue= "";
        Node current = head;

        while (current != null) {
            strValue += current.val;
            current = current.next;
        }

        return Integer.parseInt(strValue, 2);

//        long numb = Long.parseLong(strValue);
//        int res = 0;
//        while (numb > 0) {
//            value +=  Math.pow(2, res++) * (numb % 10);
//            numb = numb/10;
//        }
//
//        return (int) value;
    }

    // Merge in between 2 linked lists
    // Remove the nodes from a to the b node and replace list2 in their place
    // Refer leetcode
    private static Node mergeInBetween(Node list1, int a, int b, Node list2) {

        if (list1 == null || list2 == null)
            return null;

        Node res = list1;
        Node prev = null;
        int count = 0;

        while (list1 != null) {
            count++;

            if (count == a) {

                while (count <= b)  {
                    list1 = list1.next;
                    count++;
                }

                prev.next = list2;

                while (list2 != null && list2.next != null) {
                    list2 = list2.next;
                }

                list2.next = list1;
            }

            prev = list1;
            list1 = list1.next;

        }

        return res;
    }

    private static Node merge(Node list1, Node list2, int a, int b) {
        Node head = list1;
        Node prev = list1;
        int count = 0;

        while (list1 != null) {

            count++;

            if (count == a) {
                prev.next = list2;

                while (list2 != null && list2.next != null) {
                    list2 = list2.next;
                }
            }

            if (count == b) {
                list2.next = list1.next;
            }

            prev = list1;
            list1 = list1.next;
        }

        return head;
    }

    private static Node oddEvenList(Node head) {

        if (head == null)
            return null;

        Node current = head;
        Node odd = null, even = null, evenStart = null, oddStart = null;
        int count = 1;

        while (current != null) {

            if (count % 2 == 0) {
                if (even == null) {
                    even = current;
                    evenStart = even;
                } else {
                    even.next = current;
                    even = even.next;
                }
            }
            else {
                if (odd == null) {
                    odd = current;
                    oddStart = odd;
                } else {
                    odd.next = current;
                    odd = odd.next;
                }
            }

            current = current.next;
            count++;
        }

        if (even != null)
            even.next = null;

        odd.next = evenStart;

        return oddStart;
    }

    private static Node sortList(Node head) {

//        Node current = head;
//        int length = 0;
//        while (current != null) {
//            length++;
//            current = current.next;
//        }
//
//        int arr[] = new int[length];
//        current = head;
//
//        int count = 0;
//        while (current != null) {
//            arr[count++] = current.val;
//            current = current.next;
//        }
//
//        Arrays.sort(arr);
//        current = head;
//
//        for (int i = 0; i < arr.length; i++) {
//            current.val = arr[i];
//            current = current.next;
//        }
//
//        return head;
        if(head == null)
            return null;
        Queue<Node> pq = new PriorityQueue<>((a, b) -> (a.val - b.val));
        while(head != null){
            pq.offer(head);
            head = head.next;
        }
        Node cur = pq.poll();
        Node result = cur;
        while(!pq.isEmpty()){
            Node temp = pq.poll();
            cur.next = temp;
            cur = cur.next;
        }
        cur.next= null;

        return result;
    }

    private static Node mergeTwoSortedLists(Node l1, Node l2) {

        if (l1 == null && l2 == null)
            return null;

        Node res = null;
        Node start = null;

        while (l1 != null && l2 != null) {
            if (l1.val <= l2.val) {
                if (res == null) {
                    res = l1;
                    start = res;
                }
                else  {
                    res.next = l1;
                    res = res.next;
                }
                l1 = l1.next;
            }
            else {
                if (res == null) {
                    res = l2;
                    start = res;
                }
                else {
                    res.next = l2;
                    res = res.next;
                }
                l2 = l2.next;
            }
        }

        while (l1 != null) {
            if (res == null) {
                return l1;
            }
            res.next = l1;
            l1 = l1.next;
            res = res.next;
        }

        while (l2 != null) {
            if (res == null) {
                return l2;
            }
            res.next = l2;
            l2 = l2.next;
            res = res.next;
        }

        res.next = null;

        return start;
    }

    public boolean isPalindrome(Node head) {

        if (head == null)
            return true;

        String val = "", revVal = "";
        Node current = head;

        while (current != null) {
            val += current.val;
            current = current.next;
        }

        current = head;
        Node prev = null, next = null;

        while (current != null) {
            next = current.next;
            current.next = prev;
            prev = current;
            current = next;
        }

        while (prev != null) {
            revVal += prev.val;
            prev = prev.next;
        }

        return val.equals(revVal);
    }

    // 1, 2, 3, 4, 5, 6, 7, 8
    // n = 3

    // 3, 2, 1, 4, 5, 8, 7, 6
    static void reverseListTillNElements(Node node, int n) {

        System.out.println("Before ");
        printLinkedList(node);

        Node head = node;
        Node current = node;
        Node firstPointer = null;
        Node lastPointer = null;
        int size = 0;

        while (current != null) {
            current = current.next;
            if (size == n - 1) {
                firstPointer = current;
            }
            size++;
        }

        current = node;

        Node prev = null, next = null;
        int count = 0;

        while (current != null && count < n) {
            next = current.next;
            current.next = prev;
            prev = current;
            current = next;

            count++;
        }

        head = prev;

        while (prev.next != null) {
            prev = prev.next;
        }

        prev.next = firstPointer;
        current = head;

        for (int i = 1; i < size - n; i++) {
            current = current.next;
        }

        lastPointer = current;
        current = current.next;
        prev = null;
        next = null;

        while (current != null) {
            next = current.next;
            current.next = prev;
            prev = current;
            current = next;
        }

        lastPointer.next = prev;

        System.out.println("After ");
        printLinkedList(head);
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
