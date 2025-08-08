package LinkedList;

public class LinkedList {
    public Node head;

    private static class Node {
        private int data;
        private Node next;

        Node(int data) {
            this.data =data;
            next =null;
        }
        Node(int data,Node next) {
            this.data =data;
            this.next= next;
        }
    }

    public static void main(String[] args) {
        LinkedList linkedList = new LinkedList();

        linkedList.head=new Node(1);
        linkedList.head.next= new Node(2);
        linkedList.head.next.next= new Node(3);

        linkedList.head.next.next.next= new Node(3);
    //    linkedList.head.next.next.next= new Node(10);


        Node res = deleteNode(linkedList.head,5);
     //   int length = findLengthLinkedList(linkedList.head);

       // findMiddleNode(linkedList.head);
      //  removeReptitiveDuplicates(linkedList.head);
     //   removeDuplicates(linkedList.head);

     //   Node res = reverseLinkedList(linkedList.head);
        printList(res);
    }

    //find length of linked list
    private static int findLengthLinkedList(Node head) {
        int counter=0;
        while(head!=null) {
            counter++;
            head =head.next;
        }
        return counter;
    }

    //delete a node
    public void deleteNode(Node node) {
        node.data = node.next.data;
        node.next =node.next.next;
    }

    private static Node deleteNode(Node head, int position) {
        if (position==1) {
            head = head.next;
        } else {
            Node previous = head;
            int counter =1;

            while (counter < position-1) {
                previous = previous.next;
                counter++;
            }
          //  Node current = previous.next;
            previous.next = previous.next.next;
        }

        return head;
    }

    //find middle node of linked list
    private static Node findMiddleNode(Node head) {
        Node slowPointer= head;
        Node fastPointer=head;

        while (fastPointer!=null && fastPointer.next.next!=null) {
            slowPointer = slowPointer.next;
            fastPointer = fastPointer.next.next;
        }
        return slowPointer;
    }

  // remove duplicate number like 2,,3,3,4,5 = 2,4,5
    private static Node removeReptitiveDuplicates(Node head) {
        Node dummy = new Node(0,head);
        Node previous =dummy;

        while (head!=null) {
            if (head.next!=null && head.data == head.next.data) {
                while(head.next!=null && head.data == head.next.data) {
                    head = head.next;
                }
                previous.next = head.next;
            } else {
                previous = previous.next;
            }
            head = head.next;
        }

        return dummy.next;
    }


    // remove duplicates from sorted list like 2,3,3,4 = 2,3,4
    private static Node removeDuplicates(Node head) {

        Node currentNode = head;
        while(currentNode!=null && currentNode.next!=null) {
            if (currentNode.data==currentNode.next.data) {
                currentNode.next = currentNode.next.next;
            } else {
                currentNode = currentNode.next;
            }
        }
       return currentNode;
    }


    public static void printList(Node head) {
        Node temp = head;
        while (temp != null) {
            System.out.format("%d ", temp.data);
            temp = temp.next;
        }
        System.out.println();
    }

    // Reverse linkedlist using this function
    public static Node reverseLinkedList(Node currentNode)
    {
        Node previous = null;
        Node next = null;

        while (currentNode!=null) {
            next = currentNode.next;
            currentNode.next=previous;
            previous=currentNode;
            currentNode=next;
        }
        return previous;
    }




}
