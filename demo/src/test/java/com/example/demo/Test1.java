package com.example.demo;

public class Test1 {

    static class Node {
        Test.Node next;
        int val;

        Node (int val) {
            this.val = val;
        }
    }
    //
    static void reverseListTillNElements(Test.Node node, int n) {

        System.out.println("Before ");
        print(node);

        int count = 1;
        Test.Node firstElements = null;
        Test.Node lastElements = null;

        Test.Node current = node;
        Test.Node prev = null, next = null;

        while (count <= 3) {
            next = current.next;
            current.next = prev;
            prev = current;
            current = next;

            count++;
        }

        System.out.println("After ");
        print(prev);
    }

    public static void main(String[] args) {

        Test.Node root = new Test.Node(1);
        root.next = new Test.Node(2);
        root.next.next = new Test.Node(3);
        root.next.next.next = new Test.Node(4);
        root.next.next.next.next = new Test.Node(5);
        root.next.next.next.next.next = new Test.Node(6);
        root.next.next.next.next.next.next = new Test.Node(7);
        root.next.next.next.next.next.next.next = new Test.Node(8);

        reverseListTillNElements(root, 3);
    }

    static void print(Test.Node node) {

        while (node != null) {
            System.out.print(node.val + " ");
        }
    }
}
