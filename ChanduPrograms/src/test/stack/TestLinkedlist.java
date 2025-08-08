package test.stack;

import LinkedList.LinkedList;


public class TestLinkedlist {

    public Node head;

    public static class Node {
        private Node next;

        public Node(int data) {
            this.data = data;
        }

        private int data;

    }


    public static void main(String[] args) {
        TestLinkedlist tl = new TestLinkedlist();
        tl.head = new Node(10);
        tl.head.next = new Node(20);
        tl.head.next.next = new Node(20);
        tl.head.next.next.next = new Node(40);

       removeDuplicates(tl.head);

        Node resp =  reverseLinkedlist(tl.head);

        printList(resp);
    }

    private static Node removeDuplicates(Node head) {

        Node currentNode = head;

        while(currentNode!=null && currentNode.next!=null) {

            if(currentNode.data==currentNode.next.data) {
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

    private static Node reverseLinkedlist(Node currentNode) {
      Node previous= null;
      Node next = null;

      while (currentNode!=null) {
            next =currentNode.next;
            currentNode.next = previous;
            previous = currentNode;
            currentNode = next;

        }
      return previous;
    }

}



