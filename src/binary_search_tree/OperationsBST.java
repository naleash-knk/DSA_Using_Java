package binary_search_tree;

public class OperationsBST {
    static class Node{
        int data;
        Node left,right;

        Node(int data){
            this.data=data;
            this.left=this.right=null;
        }
    }

    static class BinarySearchTree{
        Node root;
        BinarySearchTree(){
            this.root=null;
        }

        public int minValue(Node root){
            int minv=root.data;
            while(root.left!=null){
                minv=root.left.data;
                root=root.left;
            }
            return minv;
        }

        public void inOrderTraversal(Node root){
            if(root!=null){
                inOrderTraversal(root.left);
                System.out.println(root.data);
                inOrderTraversal(root.right);
            }
        }

        // Searching Operation

        public Node search(Node root, int target){
            if(root == null || root.data == target){
                return root;
            }

            if(root.data<target){
                return search(root.right,target);
            }

            return search(root.left,target);
        }

        // Insertion Operation

        public Node insert(Node root, int element){
            if(root==null){
                root= new Node(element);
                return root;
            }

            if(element<root.data){
                root.left = insert(root.left,element);
            }
            else if(element>root.data){
                root.right = insert(root.right,element);
            }

            return root;
        }

        // Delete Operation

        public Node delete(Node root, int element){
            if(root==null){
                return root;
            }

            if(element<root.data){
                root.left = delete(root.left,element);
            }
            else if(element>root.data){
                root.right = delete(root.right,element);
            }
            else{
                if(root.left == null){
                    return root.right;
                }
                else if(root.right == null){
                    return root.left;
                }

                root.data = minValue(root.right);
                root.right=delete(root.right,root.data);
            }

            return root;
        }
    }



    public static void main(String[] args) {
        BinarySearchTree bst = new BinarySearchTree();

        Node root = null;

        root = bst.insert(root,50);
        root = bst.insert(root,30);
        root = bst.insert(root,20);
        root = bst.insert(root,40);
        root = bst.insert(root,70);
        root = bst.insert(root,60);
        root = bst.insert(root,80);

        System.out.println("In Order Traversal");

        bst.inOrderTraversal(root);

        int target = 40;

        Node searchNode = bst.search(root,40);
        if(searchNode == null){
            System.out.println(target+" is Not Found in BST");
        }
        else{
            System.out.println(target+" is Found in BST");
        }

        int deleteElement = 30;

        root = bst.delete(root,deleteElement);

        Node check = bst.search(root,deleteElement);
        if(check == null){
            System.out.println(deleteElement+" is Not Found in BST");
        }
        else{
            System.out.println(deleteElement+" is Found in BST");
        }
    }
}
                                                                                                                                                                        