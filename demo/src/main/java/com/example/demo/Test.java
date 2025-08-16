package com.example.demo;

// 1, 2, 3, 4, 5, 6, 7, 8
// n = 3

// 3, 2, 1, 4, 5, 8, 7, 6

public class Test {

    // 1, 2, 3
    // 3, 2, 1
    // size - 8

    // 1. Read
    // Array
    // 0 to n --> reverse
    // size -1 to n --> reverse

    // 2. Count till n
    // Reverse all elements till n
    // point next node to n + 1
    // Count all elements
    // size - n into a list
    // n - 1 to point to last n elements

    static class Node {
        Node next;
        int val;

        Node (int val) {
            this.val = val;
        }
    }
//
    static void reverseListTillNElements(Node node, int n) {

        System.out.println("Before ");
        print(node);

        int count = 1;
        Node firstElements = null;
        Node lastElements = null;

        Node current = node;
        Node prev = null, next = null;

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

        Node root = new Node(1);
        root.next = new Node(2);
        root.next.next = new Node(3);
        root.next.next.next = new Node(4);
        root.next.next.next.next = new Node(5);
        root.next.next.next.next.next = new Node(6);
        root.next.next.next.next.next.next = new Node(7);
        root.next.next.next.next.next.next.next = new Node(8);

        reverseListTillNElements(root, 3);
    }

    static void print(Node node) {

        while (node != null) {
            System.out.print(node.val + " ");
        }
    }
//

}

