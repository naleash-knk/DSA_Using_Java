package binary_tree;

public class TraversalTree {

    public static void main(String [] args){
        BinaryTree tree = new BinaryTree();

        tree.root = new Node(1);
        tree.root.left=new Node(2);
        tree.root.right = new Node(3);
        tree.root.left.left = new Node(4);
        tree.root.left.right = new Node(5);

        System.out.println("Pre Order Traversal");
        tree.preOrderTraversal(tree.root);

        System.out.println("Post Order Traversal");
        tree.postOrderTraversal(tree.root);

        System.out.println("In Order Traversal");
        tree.inOrderTraversal(tree.root);
    }

}

class Node {
    int data;
    Node left, right;

    public Node(int data) {
        this.data = data;
        this.left = this.right =null;
    }
}

class BinaryTree{
    Node root;
    public BinaryTree(){
        this.root=null;
    }

    public void preOrderTraversal(Node node){
        if(node!=null){
            System.out.println(node.data+" ");
            preOrderTraversal(node.left);
            preOrderTraversal(node.right);
        }
    }

    public void postOrderTraversal(Node node){
        if(node != null){
            postOrderTraversal(node.left);
            postOrderTraversal(node.right);
            System.out.println(node.data+" ");
        }
    }

    public void inOrderTraversal(Node node){
        if(node !=null){
            inOrderTraversal(node.left);
            System.out.println(node.data+" ");
            inOrderTraversal(node.right);
        }
    }
}