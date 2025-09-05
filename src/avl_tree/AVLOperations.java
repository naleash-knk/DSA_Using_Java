package avl_tree;

public class AVLOperations {

    static class Node {
        int data, height;
        Node left, right;

        Node(int d) {
            this.data = d;
            this.height = 1;   
            this.left = this.right = null;
        }
    }

    static class AVLTree {
        Node root;

        AVLTree() {
            this.root = null;
        }

        int height(Node n) {
            if (n == null) return 0;
            return n.height;
        }

        int getBalance(Node n) {
            if (n == null) return 0;
            return height(n.left) - height(n.right);
        }

    
        Node rotateRight(Node y) {
            Node x = y.left;
            Node t2 = x.right;

     
            x.right = y;
            y.left = t2;

     
            y.height = Math.max(height(y.left), height(y.right)) + 1;
            x.height = Math.max(height(x.left), height(x.right)) + 1;

            return x; 
        }

       
        Node rotateLeft(Node y) {
            Node x = y.right;
            Node t2 = x.left;

      
            x.left = y;
            y.right = t2;

            y.height = Math.max(height(y.left), height(y.right)) + 1;
            x.height = Math.max(height(x.left), height(x.right)) + 1;

            return x;
        }

        
        Node insert(Node node, int data) {
          
            if (node == null) {
                return new Node(data);
            }

            if (data < node.data) {
                node.left = insert(node.left, data);
            } else if (data > node.data) {
                node.right = insert(node.right, data);
            } else {
                
                return node;
            }

        
            node.height = 1 + Math.max(height(node.left), height(node.right));

        
            int balance = getBalance(node);

        
            if (balance > 1 && data < node.left.data) {
                return rotateRight(node);
            }

            if (balance < -1 && data > node.right.data) {
                return rotateLeft(node);
            }


            if (balance > 1 && data > node.left.data) {
                node.left = rotateLeft(node.left);
                return rotateRight(node);
            }

    
            if (balance < -1 && data < node.right.data) {
                node.right = rotateRight(node.right);
                return rotateLeft(node);
            }

            return node; 
        }

        
        Node minValNode(Node node) {
            Node current = node;
            while (current.left != null) {
                current = current.left;
            }
            return current;
        }

      
        Node deleteNode(Node root, int data) {
            
            if (root == null) {
                return null;  
            }

            if (data < root.data) {
                root.left = deleteNode(root.left, data);
            } else if (data > root.data) {
                root.right = deleteNode(root.right, data);
            } else {
             
                if ((root.left == null) || (root.right == null)) {
                    Node temp = (root.left != null) ? root.left : root.right;

                    if (temp == null) {
                     
                        root = null;
                    } else {
                     
                        root = temp;
                    }
                } else {
                   
                    Node temp = minValNode(root.right);

              
                    root.data = temp.data;

             
                    root.right = deleteNode(root.right, temp.data);
                }
            }

            if (root == null) {
                return null;
            }

    
            root.height = 1 + Math.max(height(root.left), height(root.right));


            int balance = getBalance(root);

         


            if (balance > 1 && getBalance(root.left) >= 0) {
                return rotateRight(root);
            }


            if (balance > 1 && getBalance(root.left) < 0) {
                root.left = rotateLeft(root.left);
                return rotateRight(root);
            }

            if (balance < -1 && getBalance(root.right) <= 0) {
                return rotateLeft(root);
            }

     
            if (balance < -1 && getBalance(root.right) > 0) {
                root.right = rotateRight(root.right);
                return rotateLeft(root);
            }

            return root;
        }

    
        public void inOrderTraversal(Node node) {
            if (node != null) {
                inOrderTraversal(node.left);
                System.out.println(node.data);
                inOrderTraversal(node.right);
            }
        }
    }

 
    public static void main(String[] args) {
        AVLTree avl = new AVLTree();

        avl.root = avl.insert(avl.root, 10);
        avl.root = avl.insert(avl.root, 20);
        avl.root = avl.insert(avl.root, 30);
        avl.root = avl.insert(avl.root, 40);
        avl.root = avl.insert(avl.root, 50);
        avl.root = avl.insert(avl.root, 25);

        System.out.println("After Insertion:");
        avl.inOrderTraversal(avl.root);

        int keydel = 20;
        avl.root = avl.deleteNode(avl.root, keydel);

        System.out.println("After Deletion:");
        avl.inOrderTraversal(avl.root);
    }
}
