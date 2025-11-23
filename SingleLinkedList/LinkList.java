package SingleLinkedList;


public class LinkList {
    private Link head;///private oalrak tanımaldığımız değişkenler aynı sınıfın icindeki emtotlardan erişilebilir
    private Link tail;

    public LinkList() {
        head = null;
        tail = null;
    }

    public boolean isEmpty() {
        return head == null;
        //head == null ise true gonderilir
    }

    public void insertToHead(long data) {
        Link newLink = new Link(data);
        //head null mı kontrol edilir
        if (isEmpty()) {
            tail = newLink;
            //mevcut head yeni kaydin next'i ya da
            //ilk defa veri eklenirse head null oldugu icin
        } else {

            newLink.next = head;
            //yeni head newLink'i gosterir
            head = newLink;
        }
    }
    public void insertLast(long data) {
        Link newLink = new Link(data);
        if (isEmpty())
            head = newLink;
        else
            //mevcut tail'in nexti yeni linki gosterecek
            tail.next = newLink;
        //tail artık yeni link olacak
        tail = newLink;
    }

    public long deleteFromHead() {
        long temp = head.data;
        //listede tek eleman varsa kontrol et
        if (head.next == null){
            tail = null;
        }
        //listede tek eleman varsa zaten next'i=null'dır
        //degilse head diger elemani gosterir
        head = head.next;
        return temp;
    }

    public void displayList()   {
        System.out.print("Liste (head-->tail): ");
        Link current = head;
        while (current != null) {
            current.displayLink();
            current = current.next;
        }
        System.out.println("");
    }
}

