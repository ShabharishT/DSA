public class BinaryTreeNode {

    int val;
    BinaryTreeNode left;
    BinaryTreeNode right;
    //not always required
    BinaryTreeNode next;

    public BinaryTreeNode(int val) {
        this.val = val;
        this.left = this.right = this.next = null;
    }
}
