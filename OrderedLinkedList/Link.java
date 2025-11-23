package OrderedLinkedList;

public class Link {
    public int data;
    public Link next;
    public Link prev;
   ;

    public Link(int data) {
        this.next=null;
        this.prev = null;
          this.data=data;

    }

    public void displayLink() {
        System.out.print("{" + this.data + "}");}









}


