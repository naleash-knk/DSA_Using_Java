package linear_ds.LinkedList;



class Node{
    int data;
    Node next;
    Node(int data){
        this.data = data;
        this.next = null;
    }
}

class LinkedList{
    Node head;

    LinkedList(){
        this.head = null;
    }

    // Insert at Beginning

    public void insertAtBeginning(int data){
        Node newNode = new Node(data);
        newNode.next = head;
        head=newNode;
    }

    // Insert at End

    public void insertAtEnd(int data){
        Node newNode = new Node(data);

        if(head == null){
            head = newNode;
            return;
        }

        Node current = head;
        while(current.next!=null){
            current=current.next;
        }

        current.next = newNode;
    }

    // Insert at Middle of LinkedList

    public void insertAtMiddle(int data,int position){
        Node newNode=new Node(data);

        if(head==null || position==0){
            newNode.next=head;
            head=newNode;
            return;
        }

        Node current = head;
        for(int i=0;i<position-1&&current.next!=null;i++){
            current = current.next;
        }
         if(current==null){
                throw new IllegalArgumentException("Index out of bond");
         }
            newNode.next=current.next;
            current.next=newNode;
    }

    // Delete at Beginning

    public void deleteFromBeginning(){
        if(head==null){
            return;
        }
        head=head.next;
    }

    // Delete at End

    public void deleteFromEnd(){
        if(head==null || head.next==null){
            head=null;
            return;
        }

        Node current = head;

        while(current.next.next!=null){
            current=current.next;
        }

        current.next=null;
    }

    // Delete At Middle

    public void deleteFromMiddle(int position){
        if(position==0||head==null){
            if(head!=null){
                head=head.next;
            }
            return;
        }

        Node current = head;
        for(int i=0;i<position-1&&current.next!=null;i++){
            current=current.next;
        }

        if(current==null||current.next==null){
            throw new IllegalArgumentException("Index out of bond");
        }

        current.next=current.next.next;
    }

    // Print Linked List

    public void printList(){
        Node current = head;
        while(current!=null){
            System.out.println(current.data);
            current=current.next;
        }
        System.out.println();
    }
}

public class LinkedListsss {
  
    public static void main(String[] args) {
        
        LinkedList list = new LinkedList();
        list.insertAtBeginning(1);
        list.insertAtEnd(4);
        list.insertAtMiddle(2,1);
        list.insertAtMiddle(3,2);
        list.insertAtBeginning(0);
        list.insertAtEnd(5);

        list.printList();

        list.deleteFromBeginning();

        list.printList();

        list.deleteFromEnd();

        list.printList();

        list.deleteFromMiddle(2);

        list.printList();
    }
}
