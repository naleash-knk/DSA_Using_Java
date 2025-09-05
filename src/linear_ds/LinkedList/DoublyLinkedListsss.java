package linear_ds.LinkedList;


public class DoublyLinkedListsss {
    public static void main(String[] args){
        DoublyLinkedList dll = new DoublyLinkedList();

        dll.insertBeginning(5);
        dll.insertBeginning(15);
        dll.display();
        dll.insertEnd(25);

        dll.insertAfter(dll.head.next,30);
        dll.display();

        Node0 nodeToSearch = dll.search(30);

        if(nodeToSearch==null){
            System.out.println("Node is not Found");
        }
        else{
            System.out.println("Node is Found "+nodeToSearch.data);
        }

        dll.delete(25);
        dll.display();

    }
    
}

class Node0{
    int data;
    Node0 prev;
    Node0 next;

    Node0(int data){
        this.data = data;
        this.prev=null;
        this.next=null;
    }
}

class DoublyLinkedList{
    Node0 head;
    DoublyLinkedList(){
        this.head=null;
    }

    //Method for Insert at Beginning

    void insertBeginning(int data){
        Node0 newNode = new Node0(data);
        if(head==null){
            head=newNode;
        }
        else{
            newNode.next = head;
            head.prev=newNode;
            head=newNode;
        }
    }

    //Method for Insert at End

    void insertEnd(int data){
        Node0 newNode = new Node0(data);

        if(head==null){
            head=newNode;
        }
        else{
            Node0 current = head;
            while(current.next!=null){
                current=current.next;
            }
            current.next=newNode;
            newNode.prev=current;
        }
    }

    //Methodto display the Doubly Linked List

    void display(){
        Node0 current = head;
        while(current!=null){
            System.out.println(current.data);
            current=current.next;
        }
        System.out.println();
    }

    // Method to search the value in doubly linked list

    Node0 search(int value){
        Node0 current = head;
        while(current!=null){
            if(current.data==value){
                return current;
            }
            current=current.next;
        }
        return null;
    }

    //  Method to insert a new Node after the given node

    void insertAfter(Node0 prevNode, int value){
        if(prevNode==null){
            System.out.println("Previous Node is cannot be null");
            return;
        }

        Node0 newNode = new Node0(value);

        newNode.next = prevNode.next;
        prevNode.next=newNode;
        newNode.prev=prevNode;
        if(newNode.next!=null){
            newNode.next.prev=newNode;
        }
    }

    // Method to delete a node

    void delete(int value){
        Node0 current = head;
        while(current!=null && current.data!=value){
            current=current.next;
        }


        if(current==null){
            System.out.println("Node is with value"+value+"Not Found");
        }


        if(current.prev!=null){
            current.prev.next = current.next;
        }
        else{
            head=current.next;
        }


        if(current.next!=null){
            current.next.prev=current.prev;
        }
    }

}