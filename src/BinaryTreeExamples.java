import java.util.*;
import java.util.ArrayList;

public class BinaryTreeExamples {

    static int diameter;

    public static void main(String[] args) {
        BinaryTreeNode node = new BinaryTreeNode(1);
        node.left = new BinaryTreeNode(2);
        node.right = new BinaryTreeNode(3);
        node.left.left = new BinaryTreeNode(4);
        node.left.right = new BinaryTreeNode(5);
        node.right.left = new BinaryTreeNode(6);
        node.right.right = new BinaryTreeNode(7);
        node.right.right.left = new BinaryTreeNode(9);
        node.right.left.left = new BinaryTreeNode(8);

        System.out.println("PreOrder Traversing " + preOrderTraversalIteratively(node));
        System.out.println("InOrder Traversing " + inOrderTraversalIteratively(node));
        System.out.println("PostOrder Traversing Using 2 stacks " + postOrderTraversalIterativelyUsing2Stacks(node));
        System.out.println("PostOrder Traversing " + postOrderTraversalIteratively(node));
        System.out.println("LevelOrder Traversing " + levelOrderTraversal(node));

        System.out.println("Recursive way of finding Max in BT: " + findMaxInBT(node) + "\n" +
                "Non recursive way of finding Max in BT : " + nonRecursiveWayToFindMaxInBT(node));

        System.out.println("Recursuve way of searching an element " + searchElementInBT(node,4) + "\n" +
                "Non recursive way of searching an element in BT : " + nonRecursiveWayToSearchElementInBT(node, 6));

        System.out.println("Height or Depth of a BT : " + heightOrDepthOfBT(node));

        System.out.println("Zigzag printing elements of a BT : " + zigZagPrintingOfBT(node));

        System.out.println("Zigzag printing elements of a BT using Deque : " + zigzagPrintingOfBTUsingDeque(node));

        BinaryTreeNode node1 = new BinaryTreeNode(2);
        node1.left = new BinaryTreeNode(4);
        node1.right = new BinaryTreeNode(5);

        System.out.println("Binary tree is a subtree of another Binary tree ?? " + checkIfSubtreeIsFromAnotherBinaryTree(node, node1));

        BinaryTreeNode node2 = new BinaryTreeNode(4);
        node2.left = new BinaryTreeNode(3);
        node2.left.left = new BinaryTreeNode(1);
        node2.left.left.left = new BinaryTreeNode(-1);
        node2.left.right = new BinaryTreeNode(2);
        node2.right = new BinaryTreeNode(6);
        node2.right.left = new BinaryTreeNode(5);
        node2.right.right = new BinaryTreeNode(8);
        node2.right.right.left = new BinaryTreeNode(7);
        node2.right.right.right = new BinaryTreeNode(9);

        System.out.println("Deleting an element in Binary Search Tree");
        deleteElementFromBinarySearchTree(node2, 1);
        System.out.println();

        BinaryTreeNode node3 = new BinaryTreeNode(6);
        node3.left = new BinaryTreeNode(2);
        node3.left.left = new BinaryTreeNode(1);
        node3.left.right = new BinaryTreeNode(7);
        node3.left.right.left = new BinaryTreeNode(3);
        node3.right = new BinaryTreeNode(8);

        System.out.println("Is Binary tree a Binary Search Tree ?? Time complexity O(n2): " + isBST(node3));
        System.out.println("Is Binary tree a Binary Search Tree ?? Time complexity O(n) : " + isBSTWithBetterTimeComplexity(node3));

        BinaryTreeNode bt = new BinaryTreeNode(2);
        bt.left = new BinaryTreeNode(1);
        bt.right = new BinaryTreeNode(3);
        System.out.println("Is Binary tree a Binary Search Tree ?? Time complexity O(n) : " + isBSTWithBetterTimeComplexity(bt));

        System.out.println("Sum in the range for BST " + sumOfBSTInARange(node3, 2, 7));

        System.out.println("kth smallest element in BST : " + kthSmallestInBST(node3, 2, 0).val);
        System.out.println("kth smallest element in BST iteratively : " + kthSmallestIterativelyInBST(node3, 2).val);

        BinaryTreeNode node4 = new BinaryTreeNode(6);
        node4.left = new BinaryTreeNode(2);
        node4.left.left = new BinaryTreeNode(1);
        node4.left.right = new BinaryTreeNode(3);
        node4.right = new BinaryTreeNode(8);

        sumBinaryTree(node4);
        System.out.print("Sum Binary tree : ");
        printElementsInPreOrderFashion(node4);
        System.out.println();

        //System.out.println("LCA of 2 nodes is " + LeastCommonAncestor(node3, 2, 1).val);

        BinaryTreeNode rt = modify(node4);
        System.out.println("mod " + (rt == node4));

        BinaryTreeNode node5 = new BinaryTreeNode(1);
        node5.left = new BinaryTreeNode(2);
        node5.left.left = new BinaryTreeNode(4);
        node5.left.right = new BinaryTreeNode(5);
        node5.right = new BinaryTreeNode(3);
        node5.right.left = new BinaryTreeNode(6);
        node5.right.right = new BinaryTreeNode(7);

        System.out.println("LCA of 2 nodes is " + LeastCommonAncestor(node5, 2, 7));

        verticalSumOfBT(node5);

        BinaryTreeNode circularDoublyLinkedList = BSTToCircularDLL(node5);
        System.out.println("Display circular linked list ");
        displayList(circularDoublyLinkedList);

        node5.left.left.right = new BinaryTreeNode(8);
        node5.right.left.right = new BinaryTreeNode(9);
        System.out.println("Diameter of BT : " + diameter(node5));

        diameterOfBT(node5);
        System.out.println("Diameter of BT static variable : " + diameter);

        System.out.println("Width of BT : " + widthOfBT(node5));

        System.out.println("Pointing next node to it's adjacent node ");
        pointNodeToNextAdjacentNodeInEveryLevel(node5);
        traverseThroughAdjacentNodes(node5);

        System.out.println("Inverting a tree ");
        BinaryTreeNode invert = invertTree(node3);
        printElementsInPreOrderFashion(invert);
        System.out.println();

        BinaryTreeNode node6 = new BinaryTreeNode(1);
        node6.left = new BinaryTreeNode(2);
        node6.left.left = new BinaryTreeNode(4);
        node6.left.right = new BinaryTreeNode(5);
        node6.right = new BinaryTreeNode(3);
        node6.right.left = new BinaryTreeNode(6);
        node6.right.right = new BinaryTreeNode(7);

        System.out.println("Bottom view of tree ");
        List<Integer> out = bottomToTopView(node6);
        for (int i = 0; i < out.size(); i++) {
            System.out.print(out.get(i) + " ");
        }
        System.out.println();

        printLeftView(node6);
    }

    private static List<Integer> preOrderTraversalIteratively(BinaryTreeNode node) {

        List<Integer> result = new ArrayList<>();
        Stack<BinaryTreeNode> s = new Stack<>();
        s.push(node);

        while (!s.isEmpty()) {

            BinaryTreeNode currentNode = s.pop();
            result.add(currentNode.val);

            if (currentNode.right != null)
                s.push(currentNode.right);

            if (currentNode.left != null)
                s.push(currentNode.left);
        }

        return result;
    }

    private static List<Integer> inOrderTraversalIteratively(BinaryTreeNode node) {
        List<Integer> result = new ArrayList<>();
        Stack<BinaryTreeNode> s = new Stack<>();
        BinaryTreeNode currentNode = node;
        boolean done = false;

        while(!done) {
            if (currentNode != null) {
                s.push(currentNode);
                currentNode = currentNode.left;
            } else {
                if (s.isEmpty())
                    done = true;
                else {
                    currentNode = s.pop();
                    result.add(currentNode.val);
                    currentNode = currentNode.right;
                }
            }
        }
        return result;
    }

    private static List<Integer> postOrderTraversalIterativelyUsing2Stacks(BinaryTreeNode node) {
        List<Integer> result = new ArrayList<>();

        Stack<BinaryTreeNode> s1 = new Stack<>();
        Stack<BinaryTreeNode> s2 = new Stack<>();

        s1.push(node);

        while (!s1.isEmpty()) {

            BinaryTreeNode temp = s1.pop();
            s2.push(temp);

            if (temp.left != null)
                s1.push(temp.left);

            if (temp.right != null)
                s1.push(temp.right);
        }

        while (!s2.isEmpty()) {
            result.add(s2.pop().val);
        }

        return result;
    }

    private static List<Integer> postOrderTraversalIteratively(BinaryTreeNode node) {
        List<Integer> result = new ArrayList<>();
        Stack<BinaryTreeNode> s = new Stack<>();
        BinaryTreeNode prev = null;
        s.push(node);

        while (!s.isEmpty()) {
            BinaryTreeNode curr = s.peek();

            if (prev == null || prev.left == curr || prev.right == curr) {
                if (curr.left != null)
                    s.push(curr.left);
                else if (curr.right != null)
                    s.push(curr.right);
                else {
                    result.add(curr.val);
                    s.pop();
                }
            } else if (curr.left == prev) {
                if (curr.right != null)
                    s.push(curr.right);
                else {
                    result.add(curr.val);
                    s.pop();
                }
            } else {
                result.add(curr.val);
                s.pop();
            }
            prev = curr;
        }
        return result;
    }

    private static List<Integer> levelOrderTraversal(BinaryTreeNode node) {
        List<Integer> result = new ArrayList<>();

        if (node == null)
            return result;

        Queue<BinaryTreeNode> queue = new LinkedList<>();
        queue.offer(node);
        queue.offer(null);
        int levelCount = 1;

        while (!queue.isEmpty()) {

            BinaryTreeNode tmp = queue.poll();

            if (tmp != null) {
                result.add(tmp.val);

                if (tmp.left != null)
                    queue.offer(tmp.left);

                if (tmp.right != null)
                    queue.offer(tmp.right);

            } else {
                if (!queue.isEmpty()) {
                    levelCount++;
                    queue.offer(null);
                }
            }
        }

        return result;
    }

    private static int findMaxInBT(BinaryTreeNode root) {

        int maxValue = Integer.MIN_VALUE;

        if (root != null) {
            int leftMax = findMaxInBT(root.left);
            int rightMax = findMaxInBT(root.right);

            if (leftMax > rightMax)
                maxValue = leftMax;
            else
                maxValue = rightMax;

            if (root.val > maxValue)
                maxValue = root.val;
        }

        return maxValue;
    }

    private static int nonRecursiveWayToFindMaxInBT(BinaryTreeNode root) {
        //Pre-Order Traversal
        int maxValue = Integer.MIN_VALUE;
        Stack<BinaryTreeNode> s = new Stack<>();
        s.push(root);

        while (!s.isEmpty()) {

           BinaryTreeNode tmp = s.pop();
           int data = tmp.val;

           if (data > maxValue)
               maxValue = data;

           if (tmp.right != null)
               s.push(tmp.right);

           if (tmp.left != null)
               s.push(tmp.left);
        }

        return maxValue;
    }

    private static boolean searchElementInBT(BinaryTreeNode root, int data) {

        if (root == null)
            return false;

        if (root.val == data)
            return true;

        return searchElementInBT(root.left, data) || searchElementInBT(root.right, data);
    }

    private static boolean nonRecursiveWayToSearchElementInBT(BinaryTreeNode root, int data) {
        //Level Order Traversal

        Queue<BinaryTreeNode> q = new LinkedList<>();
        q.offer(root);
        boolean flag = false;
        while (!q.isEmpty()) {

            BinaryTreeNode tmp = q.poll();

            if (tmp.val == data) {
                flag = true;
                break;
            }

            if (tmp.left != null)
                q.offer(tmp.left);

            if (tmp.right != null)
                q.offer(tmp.right);
        }

        return flag;
    }

    private static int heightOrDepthOfBT(BinaryTreeNode root) {

        Queue<BinaryTreeNode> q = new LinkedList<>();
        q.offer(root);
        q.offer(null);
        int count = 1;

        while (!q.isEmpty()) {

            BinaryTreeNode tmp = q.poll();

            if (tmp != null) {

                if (tmp.left != null)
                    q.offer(tmp.left);

                if (tmp.right != null)
                    q.offer(tmp.right);
            } else {
                if (!q.isEmpty()) {
                    count++;
                    q.offer(null);
                }

            }
        }

        return count;
    }

    private static boolean checkIfSubtreeIsFromAnotherBinaryTree(BinaryTreeNode origNode, BinaryTreeNode otherNode) {

        if (origNode == null)
            return false;

        if (otherNode == null)
            return true;

        return isIdentical(origNode, otherNode) ||
                checkIfSubtreeIsFromAnotherBinaryTree(origNode.left, otherNode) ||
                 checkIfSubtreeIsFromAnotherBinaryTree(origNode.right, otherNode);
    }

    private static boolean isIdentical(BinaryTreeNode n1, BinaryTreeNode n2) {

        if (n1 == null && n2 == null)
            return true;

        if (n1 == null || n2 == null)
            return false;

        return n1.val == n2.val &&
                isIdentical(n1.left, n2.left) &&
                  isIdentical(n1.right, n2.right);
    }

    // Prints 1, 2, 3, 7, 6, 5, 4, 8, 9
    // we can also make it to 1, 3, 2, 4, 5, 6, 7, 9, 8 by changing the flag
    private static List<Integer> zigZagPrintingOfBT(BinaryTreeNode root) {

        //Using level order traversal
        List<Integer> res = new ArrayList<>();
        Queue<BinaryTreeNode> q = new LinkedList<>();
        q.offer(root);
        //Passing null to identify each levels
        q.offer(null);
        boolean flip = false;
        Stack<Integer> s = new Stack<>();

        while (!q.isEmpty()) {

            BinaryTreeNode currentNode = q.poll();

            if (currentNode != null) {

                if (!flip) {
                    res.add(currentNode.val);
                } else {
                    s.push(currentNode.val);
                }

                if (currentNode.left != null)
                    q.offer(currentNode.left);

                if (currentNode.right != null)
                    q.offer(currentNode.right);

            } else {

                if (flip) {
                    while (!s.isEmpty()) {
                        res.add(s.pop());
                    }
                }

                if (!q.isEmpty()) {
                    // One level completed
                    q.offer(null);
                    flip = !flip;
                }
            }
        }

        return res;
    }

    // Prints 1, 3, 2, 4, 5, 6, 7, 9, 8
    // Need to see how we can make it 1, 2, 3, 7, 6, 5, 4, 8, 9
    private static List<Integer> zigzagPrintingOfBTUsingDeque(BinaryTreeNode root) {

        List<Integer> res = new ArrayList<>();
        Deque<BinaryTreeNode> d = new LinkedList<>();
        d.offer(root);

        // O(n) and O(n)

        // Direction 0 shows print right to left
        // and for Direction 1 left to right
        int dir = 0;
        while (d.size() > 0)
        {
            int size = d.size();
            while (size-->0)
            {
                // One whole level
                // will be print in this loop

                if (dir == 0)
                {
                    BinaryTreeNode temp = d.pollLast();

                    if (temp.right != null)
                        d.addFirst(temp.right);
                    if (temp.left != null)
                        d.addFirst(temp.left);
                    res.add(temp.val);
                }
                else
                {
                    BinaryTreeNode temp = d.pollFirst();

                    if (temp.left != null)
                        d.addLast(temp.left);
                    if (temp.right != null)
                        d.addLast(temp.right);
                    res.add(temp.val);
                }
            }

            // Direction change
            dir = 1 - dir;
        }

        // ----------------------------------------------------------
        // My solution
//        while(!deque.isEmpty()) {
//
//            if (!flag) {
//                node node = deque.pollFirst();
//
//                if (node != null) {
//
//                    res.add(node.val);
//
//                    if (node.left != null)
//                        deque.addLast(node.left);
//
//                    if (node.right != null)
//                        deque.addLast(node.right);
//                }
//                else {
//                    if (!deque.isEmpty()) {
//                        flag = !flag;
//                        deque.addFirst(null);
//                    }
//                }
//            }
//            else {
//                node node = deque.pollLast();
//
//                if (node != null) {
//
//                    res.add(node.val);
//
//                    if (node.right != null)
//                        deque.addFirst(node.right);
//
//                    if (node.left != null)
//                        deque.addFirst(node.left);
//                }
//                else {
//                    if (!deque.isEmpty()) {
//                        flag = !flag;
//                        deque.addLast(null);
//                    }
//                }
//            }
//        }

        return res;
    }

    public BinaryTreeNode insertIntoBST(BinaryTreeNode root, int val) {

        if (root == null)
            return new BinaryTreeNode(val);

        BinaryTreeNode current = root;
        boolean flag = false;

        while (!flag) {

            if (current.val == val)
                flag = true;

            if (val < current.val) {
                if (current.left == null) {
                    current.left = new BinaryTreeNode(val);
                }
                current = current.left;
            }

            if (val > current.val) {
                if (current.right == null) {
                    current.right = new BinaryTreeNode(val);
                }
                current = current.right;
            }
        }
        
        return root;
    }

    // TODO - There are still some use cases which doesn't work (as per Leetcode)
    // Better to follow recursion approach
    private static void deleteElementFromBinarySearchTree(BinaryTreeNode root, int key) {

        printElementsInPreOrderFashion(root);

        if (root == null)
            return;

        if (root.val == key && root.left == null && root.right == null) {
            return;
        }

        BinaryTreeNode actual = root;
        BinaryTreeNode current = root;

        while (root != null) {

            if (key < root.val) {
                current = root;
                root = root.left;
            }

            else if (key > root.val) {
                current = root;
                root = root.right;
            }

            else {

                if (root.left != null && root.right != null) {
                    int val = findMinElementOnRightTree(root);
                    root.val = val;
                }
                else if (root.left != null) {
                    if (current == root && current == actual) {
                        actual = root.left;
                    }
                    else {
                        if(root.left.val < current.val) {
                            current.left = root.left;
                        } else {
                            current.right = root.left;
                        }
                    }
                }
                else if (root.right != null) {
                    if (current == root && current == actual) {
                        actual = root.right;
                    } else {
                        if (root.right.val > current.val) {
                            current.right = root.right;
                        } else {
                            current.left = root.right;
                        }
                    }
                }
                else {
                    if (root.val < current.val) {
                        current.left = null;
                    } else {
                        current.right = null;
                    }
                }
                break;
            }
        }

        System.out.println();
        // Print after deleting
        printElementsInPreOrderFashion(actual);
    }

    private static int findMinElementOnRightTree(BinaryTreeNode node) {
        int val;
        BinaryTreeNode prev = node;
        if (node.right != null && node.right.left != null) {
            node = node.right;
            while (node.left != null) {
                prev = node;
                node = node.left;
            }
            val = node.val;
            prev.left = null;
        }
        else {
            val = node.right.val;
            node.right = node.right.right;
        }

        return val;
    }

//                4
//
//          3           6
//
//      1       2   5       8

//                      7       9
    /* A recursive function to
           delete an existing key in BST
        */
    // 
    // Find inorder successor of the node. 
    // Copy contents of the inorder successor to the node and delete the inorder successor. 
    // Note that inorder predecessor can also be used. The important thing to note is, inorder successor is needed only when right child is not empty.
    // In this particular case, inorder successor can be obtained by finding the minimum value in right child of the node.
    // TODO (Could be inorder successor or inorder predecessor

    // This method mainly calls deleteRec()
    //  void deleteKey(int key) { root = deleteRec(root, key); }

    BinaryTreeNode deleteRec(BinaryTreeNode root, int data)
    {
        /* Base Case: If the tree is empty */
        if (root == null)
            return null;

        /* Otherwise, recur down the tree */
        if (data < root.val)
            root.left = deleteRec(root.left, data);
        else if (data > root.val)
            root.right = deleteRec(root.right, data);

            // if val is same as root's
            // val, then This is the
            // node to be deleted
        else {
            // node with only one child or no child
            if (root.left == null)
                return root.right;
            else if (root.right == null)
                return root.left;

            // node with two children: Get the inorder
            // successor (smallest in the right subtree)
            root.val = minElementOnRightTree(root.right);

            // Delete the inorder successor
            root.right = deleteRec(root.right, root.val);
        }

        return root;
    }

    int minElementOnRightTree(BinaryTreeNode root)
    {
        int minv = root.val;
        while (root.left != null)
        {
            minv = root.left.val;
            root = root.left;
        }
        return minv;
    }

    private static void printElementsInPreOrderFashion(BinaryTreeNode root) {

        if (root != null) {
            System.out.print(" " + root.val);
            printElementsInPreOrderFashion(root.left);
            printElementsInPreOrderFashion(root.right);
        }
    }

    private static Integer findMaxInBST(BinaryTreeNode root) {

        if (root == null) {
            return null;
        }

        if (root.right == null) {
            return root.val;
        }

        return findMaxInBST(root.right);
    }

    private static Integer findMinInBST(BinaryTreeNode root) {

        while (root != null) {

            if (root.left == null)
                return root.val;

            root = root.left;
        }

        // 0 or null
        return null;
    }

    //Time complexity O(n2) as it traverses twice recursively
    private static boolean isBST(BinaryTreeNode root) {

        if (root == null)
            return true;

        if (root.left != null && findMaxInBST(root.left) > root.val)
            return false;

        if (root.right != null && findMinInBST(root.right) < root.val)
            return false;

        if (!isBST(root.left) || !isBST(root.right))
            return false;

        return true;
    }

    //Time complexity O(n)
    private static boolean isBSTWithBetterTimeComplexity(BinaryTreeNode root)  {
//        return isBSTUtil(root, Integer.MIN_VALUE,
//                Integer.MAX_VALUE);

        return isBSTUtilIteratively(root, Integer.MIN_VALUE,
                Integer.MAX_VALUE) && isBSTUtilIteratively(root.left, Integer.MIN_VALUE,
                Integer.MAX_VALUE) && isBSTUtilIteratively(root.right, Integer.MIN_VALUE,
                Integer.MAX_VALUE);
    }

    /* Returns true if the given tree is a BST and its
      values are >= min and <= max. */
    private static boolean isBSTUtil(BinaryTreeNode node, int min, int max)
    {
        /* an empty tree is BST */
        if (node == null)
            return true;

        /* false if this node violates the min/max constraints */
        if (node.val < min || node.val > max)
            return false;

        /* otherwise check the subtrees recursively
        tightening the min/max constraints */
        // Allow only distinct values
        return (isBSTUtil(node.left, min, node.val -1) &&
                isBSTUtil(node.right, node.val +1, max));
    }

    /* Returns true if the given tree is a BST and its
     values are >= min and <= max. */
    private static boolean isBSTUtilIteratively(BinaryTreeNode node, int min, int max)
    {
        while (node != null) {

            if (node.val < min || node.val > max)
                return false;

            if (node.left != null) {
                max = node.val - 1;
                node = node.left;
            }

            if (node.right != null) {
                min = node.val + 1;
                node = node.right;
            }

            if (node.left == null && node.right == null)
                return true;
        }

        return true;
    }

    //Some problem here as the right value is not getting displayed
    private static BinaryTreeNode kthSmallestInBST(BinaryTreeNode root, int k, int count) {
        //count cannot be declared here as it's
        //a recursive call

        if (root!= null) {
            BinaryTreeNode left = kthSmallestInBST(root.left, k, count);

            if (left != null)
                return left;

            if (++count == k)
                return root;

            return kthSmallestInBST(root.right, k, count);
        }
        return null;
    }

    private static BinaryTreeNode kthSmallestIterativelyInBST(BinaryTreeNode root, int k) {

         int count = 0;

         Stack<BinaryTreeNode> s = new Stack<>();
         BinaryTreeNode currentNode = root;
         boolean done = false;

         while (!done) {
             if (currentNode != null) {
                 s.push(currentNode);
                 currentNode = currentNode.left;
             } else {
                 if (s.isEmpty())
                     done = true;

                 currentNode = s.pop();
                 count++;
                 if (count == k)
                     return currentNode;
                 currentNode = currentNode.right;
             }
         }

        return null;
    }

    public int kthSmallest(BinaryTreeNode root, int k) {

        if (root == null)
            return 0;

        List<Integer> list = new ArrayList<>();
        traverse(root, list);

        return list.get(k - 1); // As list starts from 0
    }

    private void traverse(BinaryTreeNode root, List<Integer> list) {

        if (root != null) {
            traverse(root.left, list);
            list.add(root.val);
            traverse(root.right, list);
        }
    }

    // The value of leaf nodes are changed to zero
    private static BinaryTreeNode sumBinaryTree(BinaryTreeNode root) {
        int sumCount = 0;

        if (root != null) {
            BinaryTreeNode left = sumBinaryTree(root.left);
            BinaryTreeNode right = sumBinaryTree(root.right);

            if (left != null) {
                sumCount+= left.val;
                // Make leaf nodes 0
                if (left.left == null && left.right == null) {
                    left.val = 0;
                }
            }

            if (right != null) {
                sumCount+= right.val;
                // Make leaf nodes 0
                if (right.left == null && right.right == null) {
                    right.val = 0;
                }
            }

            if (left == null && right == null) {
                return root;
            }

            root.val = sumCount;
        }

        return root;
    }

    private static BinaryTreeNode LeastCommonAncestor (BinaryTreeNode root, int a, int b) {

        if (root == null)
            return null;

        // If either n1 or n2 matches with root's key, report
        // the presence by returning root (Note that if a key is
        // ancestor of other, then the ancestor key becomes LCA
        if (root.val == a || root.val == b)
            return root;

        // Look for keys in left and right subtrees
        BinaryTreeNode left = LeastCommonAncestor(root.left, a, b);
        BinaryTreeNode right = LeastCommonAncestor(root.right, a, b);

        // If both of the above calls return Non-NULL, then one key
        // is present in one subtree and other is present in other,
        // So this node is the LCA
        if (left != null && right != null)
            return root;                //Nodes are each on a separate branch
        else
            return left != null ? left: right; //// Otherwise check if left subtree or right subtree is LCA
    }

    private static BinaryTreeNode modify (BinaryTreeNode root) {
        root = new BinaryTreeNode(10);

        return root;
    }

    private static void vSum(Map<Integer, Integer> hash, BinaryTreeNode root, int c) {

        // Root is 0, left node is -1 and right node is +1

        if (root.left != null)
            vSum(hash, root.left, c-1);

        if (root.right != null)
            vSum(hash, root.right, c+1);

        int data = 0;

        if (hash.containsKey(c))
            data = hash.get(c);

        hash.put(c, root.val + data);
    }

    private static void verticalSumOfBT(BinaryTreeNode root) {
        Map<Integer, Integer> map = new HashMap<>();
        vSum(map, root, 0);
        System.out.println();

        for (int k: map.keySet())
            System.out.println("key(pos):"+k + " sum: " + map.get(k));
    }

    private static BinaryTreeNode BSTToCircularDLL(BinaryTreeNode root) {

        List<Integer> list = new ArrayList<>();

        inOrderTraversal(root, list);

        BinaryTreeNode head = new BinaryTreeNode(list.get(0));

        BinaryTreeNode current = head;

        for (int i=1; i<list.size(); i++) {
            BinaryTreeNode tmp = current;
            current.right = new BinaryTreeNode(list.get(i));
            current = current.right;
            current.left = tmp;
        }
        //TODO - Commenting otherwise this will be an infinite loop
//        current.right = head; // To make the DLL
//        head.left = current;  // circular

        return head;
    }

    private static void inOrderTraversal(BinaryTreeNode root, List<Integer> res) {

        if (root != null) {
            inOrderTraversal(root.left, res);
            res.add(root.val);
            inOrderTraversal(root.right, res);
        }
    }

    private static void displayList (BinaryTreeNode node) {

        while (node != null) {
            System.out.println(node.val);
            node = node.right;
        }
    }

    // Recursive way of finding Diameter
    private static int diameterOfBT (BinaryTreeNode root) {
        int left, right;

        if (root == null)
            return 0;

        left = diameterOfBT(root.left);
        right = diameterOfBT(root.right);

        if (left + right + 1 > diameter)
            diameter = left + right + 1;

        return Math.max(left, right) + 1;
    }

    static class A {
        int result = Integer.MIN_VALUE;
    }

    private static int height(BinaryTreeNode root, A a) {

        if (root == null)
            return 0;

        int left_height = height(root.left, a);
        int right_height = height(root.right, a);

        a.result = Math.max(a.result, 1 + left_height + right_height);

        return 1 + Math.max(left_height, right_height);
    }

    private static int diameter(BinaryTreeNode root) {

        A a = new A();
        height(root, a);
        return a.result;
    }

    private static int widthOfBT (BinaryTreeNode root) {

        Queue<BinaryTreeNode> q = new LinkedList<>();
        q.offer(root);
        q.offer(null);
        int width = 0;
        int count = 0;

        while (!q.isEmpty()) {

            BinaryTreeNode tmp = q.poll();

            if (tmp != null) {

                count++;

                if (tmp.left != null) {
                    q.offer(tmp.left);
                }

                if (tmp.right != null) {
                    q.offer(tmp.right);
                }
            }
            else {

                if (count > width) {
                    width = count;
                }

                count = 0;

                if(!q.isEmpty()) {
                    q.offer(null);
                }
            }
        }

        return width;
    }

    private static void pointNodeToNextAdjacentNodeInEveryLevel(BinaryTreeNode node) {

        Queue<BinaryTreeNode> q = new LinkedList<>();
        q.offer(node);
        q.offer(null);

        BinaryTreeNode prev = null;

        while (!q.isEmpty()) {

            BinaryTreeNode temp = q.poll();

            if (prev == null) {
                prev = temp;
            } else {
                prev.next = temp;
                prev = temp;
            }

            if (temp != null) {

                if (temp.left != null) {
                    q.offer(temp.left);
                }

                if (temp.right != null) {
                    q.offer(temp.right);
                }

            }
            else {
                if (!q.isEmpty()) {
                    q.offer(null);
                    prev = null;
                }
            }
        }
    }

    private static void traverseThroughAdjacentNodes(BinaryTreeNode node) {

        System.out.println("Root next " + node.next);
        System.out.println("Root left next " + node.left.next.val);
        System.out.println("Root right next " + node.right.next);
        System.out.println("Root left left next " + node.left.left.next.val);
        System.out.println("Root left right next " + node.left.right.next.val);
        System.out.println("Root right left next " + node.right.left.next.val);
    }

    private static BinaryTreeNode invertTree(BinaryTreeNode root) {

        // This is recursive and easier

//        if (root != null) {
//            node temp = root.left;
//            root.left = root.right;
//            root.right = temp;
//
//            invertTree(root.left);
//            invertTree(root.right);
//        }

        if (root == null)
            return null;

        Stack<BinaryTreeNode> s = new Stack<>();
        s.push(root);

        while (!s.isEmpty()) {

            BinaryTreeNode temp = s.pop();

            if (temp.right != null) {
                s.push(temp.right);
            }

            if (temp.left != null) {
                s.push(temp.left);
            }

            BinaryTreeNode swap = temp.left;
            temp.left = temp.right;
            temp.right = swap;
        }

        return root;
    }

    // Given two binary trees original and cloned and given a reference to a node target in the original tree.
    //
    // The cloned tree is a copy of the original tree.
    //
    // Return a reference to the same node in the cloned tree.
    public final BinaryTreeNode getTargetCopy(final BinaryTreeNode original, final BinaryTreeNode cloned, final BinaryTreeNode target) {

        int count = preOrderTraversalOfOriginal(original, target);

        return preOrderTraversalOfCloned(cloned, target, count);
    }

    private int preOrderTraversalOfOriginal(BinaryTreeNode node, BinaryTreeNode target) {

        int count = 0;

        Stack<BinaryTreeNode> s = new Stack<>();
        s.push(node);

        while (!s.isEmpty()) {

            BinaryTreeNode temp = s.pop();
            count++;

            if (temp.val == target.val) {
                return count;
            }

            if (temp.right != null)
                s.push(temp.right);

            if (temp.left != null)
                s.push(temp.left);
        }

        return count;
    }

    private BinaryTreeNode preOrderTraversalOfCloned(BinaryTreeNode node, BinaryTreeNode target,
                                               int actualCount) {

        Stack<BinaryTreeNode> s = new Stack<>();
        s.push(node);
        int count = 0;

        while (!s.isEmpty()) {
            BinaryTreeNode temp = s.pop();
            count++;

            if (temp.val == target.val && count == actualCount) {
                return temp;
            }

            if (temp.right != null)
                s.push(temp.right);

            if (temp.left != null)
                s.push(temp.left);
        }

        return null;
    }

    private static int deepestLeavesSum(BinaryTreeNode root) {

        int sum = 0;
        Queue<BinaryTreeNode> q = new LinkedList<>();
        q.offer(root);
        q.offer(null);

        while (!q.isEmpty()) {

            BinaryTreeNode temp = q.poll();

            if (temp != null) {

                sum += temp.val;

                if (temp.left != null)
                    q.offer(temp.left);

                if (temp.right != null)
                    q.offer(temp.right);

            } else {
                if (!q.isEmpty()) {
                    q.offer(null);
                    sum = 0;
                }
            }
        }

        return sum;
    }

    public int maxLevelSum(BinaryTreeNode root) {

        if (root == null)
            return 0;

        int count = 0, sum = root.val, level = 0, maxLevel = 1;
        Queue<BinaryTreeNode> q = new LinkedList<>();
        q.offer(root);
        q.offer(null); //level 1

        while (!q.isEmpty()) {

            BinaryTreeNode temp = q.poll();

            if (temp != null) {

                count += temp.val;

                if (temp.left != null) {
                    q.offer(temp.left);
                }

                if (temp.right != null) {
                    q.offer(temp.right);
                }

            }
            else {
                level++;  // When we encounter null we increase level

                if (count > sum) {
                    sum = count;
                    maxLevel = level;
                }

                count = 0;

                if (!q.isEmpty()) {
                    q.offer(null);
                }
            }
        }

        return maxLevel;
    }

    public boolean isSymmetricAroundCenter(BinaryTreeNode root) {

        if (root == null)
            return false;

        return isMirror(root.left, root.right);
    }

    private boolean isMirror(BinaryTreeNode left, BinaryTreeNode right) {

        if (left == null && right == null)
            return true;

        if (left == null || right == null)
            return false;

        return left.val == right.val &&
                 isMirror(left.right, right.left) &&
                    isMirror(left.left, right.right);
    }

    // Given the root of a binary tree and an integer targetSum, return true
    // if the tree has a root-to-leaf path such that adding up all the values along the path equals targetSum.
    private static boolean hasPathSum(BinaryTreeNode root, int targetSum) {

        if (root == null)
            return targetSum == 0;

        return hasPathSum(root.left, targetSum - root.val)
                || hasPathSum(root.right, targetSum - root.val);
    }

    // Not sure if this is a right question as usually it is just the
    // bottom view (leaf nodes) of a tree
    private static List<Integer> bottomToTopView(BinaryTreeNode root){

        if (root == null)
            return null;

        List<Integer> res = new ArrayList<>();
        List<Integer> out = new ArrayList<>();
        Queue<BinaryTreeNode> q = new LinkedList<>();
        q.offer(root);
        q.offer(null);
        res.add(null);

        while (!q.isEmpty()) {

            BinaryTreeNode temp = q.poll();

            if (temp != null) {

                res.add(temp.val);

                if (temp.left != null)
                    q.offer(temp.left);

                if (temp.right != null)
                    q.offer(temp.right);
            }
            else {
                if (!q.isEmpty()) {
                    q.offer(null);
                    res.add(null);
                }
            }
        }

        // list -  null 1 null 2 3 null 4 5 6 7
        // out - 4 5 6 7 2 3 1
        for (int i = res.size() - 1; i >= 0; i--) {

            if (res.get(i) == null) {
                for (Integer j = i+1; j < res.size() && res.get(j) != null; j++) {
                    out.add(res.get(j));
                }
            }
        }

        return out;
    }

    // https://www.hackerrank.com/challenges/tree-huffman-decoding/problem?isFullScreen=true
    // TODO Huffman coding

    // ="1001011"
    //Processing the string from left to right.
    //S[0]='1' : we move to the right child of the root. We encounter a leaf node with value 'A'. We add 'A' to the decoded string.
    //We move back to the root.
    //
    //S[1]='0' : we move to the left child.
    //S[2]='0' : we move to the left child. We encounter a leaf node with value 'B'. We add 'B' to the decoded string.
    //We move back to the root.
    //
    //S[3] = '1' : we move to the right child of the root. We encounter a leaf node with value 'A'. We add 'A' to the decoded string.
    //We move back to the root.
    //
    //S[4]='0' : we move to the left child.
    //S[5]='1' : we move to the right child. We encounter a leaf node with value C'. We add 'C' to the decoded string.
    //We move back to the root.
    //
    // S[6] = '1' : we move to the right child of the root. We encounter a leaf node with value 'A'. We add 'A' to the decoded string.
    //We move back to the root.
    //
    //Decoded String = "ABACA"

    void decode(String s, BinaryTreeNode root) {

        if (root == null || s == null) {
            System.out.println("");
            return;
        }

        BinaryTreeNode current = root;
        char charArr[] = s.toCharArray();
        String res = "";

        for (int i = 0; i < charArr.length; i++){

            switch(charArr[i]) {
                case '0' : current = current.left;
                    if (current.left != null || current.right != null) {
                        continue;
                    }
                    else {
                        res += current.val;
                        current = root;
                    }
                    break;
                case '1' : current = current.right;
                    if (current.left != null || current.right != null) {
                        continue;
                    }
                    else {
                        res += current.val;      // ABACA
                        current = root;
                    }
                    break;
                default: break;
            }

        }
        System.out.println(res);
    }

    private void TopView(BinaryTreeNode root)
    {
        class QueueObj {
            BinaryTreeNode node;
            int hd;

            QueueObj(BinaryTreeNode node, int hd)
            {
                this.node = node;
                this.hd = hd;
            }
        }
        Queue<QueueObj> q = new LinkedList<>();
        Map<Integer, BinaryTreeNode> topViewMap = new TreeMap<>();

        if (root == null) {
            return;
        }
        else {
            q.add(new QueueObj(root, 0));
        }

        System.out.println(
                "The top view of the tree is : ");

        // count function returns 1 if the container
        // contains an element whose key is equivalent
        // to hd, or returns zero otherwise.
        while (!q.isEmpty()) {
            QueueObj current = q.poll();
            if (!topViewMap.containsKey(current.hd)) {
                topViewMap.put(current.hd, current.node);
            }

            if (current.node.left != null) {
                q.add(new QueueObj(current.node.left,
                        current.hd - 1));
            }
            if (current.node.right != null) {
                q.add(new QueueObj(current.node.right,
                        current.hd + 1));
            }
        }
        for (Map.Entry<Integer, BinaryTreeNode> entry :
                topViewMap.entrySet()) {
            System.out.print(entry.getValue().val);
        }
    }

    static int sum = 0;
    private static int sumOfBSTInARange(BinaryTreeNode root, int low, int high) {

        if (root == null)
            return 0;

        dfs(root, low, high);

        return sum;
    }

    private static void dfs(BinaryTreeNode root, int low, int high) {

        if (root == null)
            return;

        if (root.val >= low && root.val <= high) {
            sum += root.val;
        }

        if (root.val >= low) {
            dfs(root.left, low, high);
        }

        if (root.val <= high) {
            dfs(root.right, low, high);
        }
    }

    static void printReverseFromBottomToTop(BinaryTreeNode root) {

        if (root == null)
            return;

        Queue<BinaryTreeNode> q = new LinkedList<>();
        Stack<Integer> s = new Stack<>();
        q.offer(root);
        q.offer(null);
        s.push(null);
        List<Integer> list = new ArrayList<>();
        // q A null B C
        // s A null C B null G F E D null
        while (!q.isEmpty()) {

            BinaryTreeNode current = q.poll();

            if (current != null) {

                s.push(current.val);

                if (current.left != null) {
                    q.offer(current.left);
                }

                if (current.right != null) {
                    q.offer(current.right);
                }

            } else {
                if (!q.isEmpty()) {
                    q.offer(null);
                    s.push(null);
                }
            }
        }

        while (!s.isEmpty()) {

            Integer ch = s.pop();   // A null B C

            if (ch != null) {
                list.add(ch); // G F E D null // C B null // A
            } else {
                for (int i = list.size() - 1; i >= 0; i--) {
                    System.out.print(list.get(i) + " ");  // B C
                }
                list.clear();
            }

        }

    }

    static void printLeftView(BinaryTreeNode node) {
        Queue<BinaryTreeNode> q = new LinkedList<>();
        q.offer(node);
        q.offer(null);

        System.out.println("Left view ");

        boolean printLeft = false;

        while (!q.isEmpty()) {

            BinaryTreeNode tmp = q.poll();

            if (tmp != null) {

                if (!printLeft) {
                    System.out.print(tmp.val + " ");
                    printLeft = true;
                }

                if (tmp.left != null)
                    q.offer(tmp.left);

                if (tmp.right != null)
                    q.offer(tmp.right);

            } else {
                if (!q.isEmpty()) {
                    q.offer(null);
                    printLeft = false;
                }
            }
        }

        System.out.println();
    }
    
    class DistinctRootToLeafIntegers {
        public int solution(BinaryTreeNode root) {
            // write your code in Java SE 8

            if (root == null)
                return -1;

            if (root.left == null && root.right == null) {
                return 1;
            }

            int path[] = new int[500];
            List<Integer> result = new ArrayList<>();
            findAllNodesFromRoot(root, path, 0, result);

            return Collections.max(result);
        }

        void findAllNodesFromRoot(BinaryTreeNode node, int path[], int length, List<Integer> result) {
            if (node == null)
                return;

            path[length] = node.val;
            length++;

            if (node.left == null && node.right == null) {
                result.add(uniqueIntegers(path, length));
            }
            else {
                findAllNodesFromRoot(node.left, path, length, result);
                findAllNodesFromRoot(node.right, path, length, result);
            }
        }

        private int uniqueIntegers(int path[], int length) {
            int count = 0;
            List<Integer> result = new ArrayList<>();

            for (int i = 0; i < length; i++) {
                if (!result.contains(path[i])) {
                    result.add(path[i]);
                    count++;
                } else {
                    break;
                }
            }

            return count;
        }
    }

}
