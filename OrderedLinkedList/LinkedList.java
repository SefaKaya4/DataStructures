package OrderedLinkedList;

public class LinkedList {

    private Link head;
    private Link tail;

    public LinkedList() {
        this.head = null;
        this.tail = null;
    }

    public boolean isEmpty() {
        return head == null && tail == null;


    }
  public void  insertUnsorted(){
        





  }

    public void displayForward() {
        if (isEmpty()) {

            System.out.println("liste boş");
            return;


        }
        System.out.println("doubly linked list from head to tail ");
        Link current = head;

        while (current != null) {

            current.displayLink();
            current = current.next;

        }
        System.out.println();

    }

    public void insertto(int data) {

        Link newLink = new Link(data);

        if (isEmpty()) {

            tail = newLink;
            head = newLink;
            return;
        }
        newLink.next = this.head;
        this.head.prev = newLink;
        this.head = newLink;


    }

    public void instertotail(int data) {

        Link newLink = new Link(data);


        if (isEmpty()) {

            tail = newLink;
            head = newLink;
            return;

        }

        tail.next = newLink;
        newLink.prev = tail;
        tail = newLink;

    }


    public void insertSorted(int data) {

        Link newLink = new Link(data);
        if (isEmpty()) {
            head = newLink;
            tail = newLink;
            return;
        }

        if (data < head.data) {
            newLink.next = head;
            head.prev = newLink;
            head = newLink;
            return;
        }

        if (data > tail.data) {
            tail.next = newLink;
            newLink.prev = tail;
            tail = newLink;
            return;
        }

        Link current = head;
        while (current != null && current.data < data) {
            current = current.next;


        }

        newLink.next = current;
        newLink.prev = current.prev;
        current.prev.next = newLink;
        current.prev = newLink;


    }


}






