package DoublyLinkkedList;


public class LinkList {
    private Link head;
    private Link tail;

    public LinkList(){
        head = null;
        tail = null;
    }

    public boolean isEmpty(){
        return head == null;
    }

    public void insertFirst(long data){
        Link newLink = new Link(data);

        if (isEmpty()) {
            //liste bossa hem head hem tail
            //yeni dugumu isaret eder
            tail = newLink;
           head=newLink;
        }
        else {
            head.previous = newLink;
        }
            newLink.next = head;
            head = newLink;
    }

    public void insertToTail(long data){
        Link newLink =new Link(data);

        if (isEmpty()) {
            //liste bossa hem head hem tail
            //yeni dugumu isaret eder
            head = newLink;
        }
        else {
            tail.next = newLink;
            newLink.previous = tail;
        }
        tail = newLink;
    }

    public Link deleteFirst(){
        //ilk dugum gecici degiskene kaydedilir
        Link temp = head;

        //listede tek eleman varsa
        if (head.next == null) {//listede tek elaman var demek
            //liste tamamen bos hale getirilir
            tail = null;
        }
        //ikinci dugumun previous'i null olur
        //yani yeni head'in previous baglantisi kaldirilir
        //basta olacagi icin yeni head previous null olmali
        else {
            head.next.previous = null;
        }
        //head bir sonraki dugume kaydirilir
        head = head.next;
        //silinen head dugumu geri dondurulur
        //silinen dugum bilgisine disardan erismek icin
        return temp;
    }

    public Link deleteFromTail(){
        //son dugum gecici bir degiskene kaydedilir
        Link temp = tail;

        //listede tek eleman varsa
        if (head.next == null) {
            //liste tamamen bos hale getirilir
            head = null;

        }
        else {
            //yeni tail olan dugumun bir next baglantisi yok
            //sonda olacagi icin yeni tail'in next'i null olmali
            tail.previous.next = null;
        }
        //tail bir onceki dugum yapilir
        //eski tail listeden cikar
        tail = tail.previous;
        //silinen tail dugumu geri dondurulur
        //silinen dugum bilgisine disardan erismek icin
        return temp;
    }
    public Link deleteKey(long key){
        //listenin basindan basla
        Link current = head;

        //anahtari aramak icin listeyi dolas
        while (current.data != key) {
            current = current.next;
            //anahtar bulunamadiysa ve sona gelindiyse null dondur
            if (current == null) {
                return null;
            }
        }
        //silinecek dugum bastaysa
        if (current == head){
            head = current.next;
            head.previous=null;
        }
        //ortadaysa onceki dugumun next'ini guncelle
        else {
            current.previous.next = current.next;
        }
        //silinecek dugum sondaysa
        if (current == tail) {
            tail = current.previous;
            tail.next=null;
        }
        //aradaysa sonraki dugumun previous'ini guncelle
        else {
            current.next.previous = current.previous;
        }
        //silinen dugumu dondur
        return current;
    }

    public Link find(long key){
        //listenin basindan aramaya basla
        Link current = head;

        //anahtar bulunana kadar donguyu devam ettir
        while (current.data != key){
            current = current.next;
            //anahtar bulunamadi ve sona gelindiyse
            if (current == null) {
                return null;
            }
        }
        //anahtar bulunduysa ilgili dugumu dondur
        return current;
    }








    public void delete(long d){
        //belirtilen degere sahip dugumu bul
        //bulunamazsa null gelir
        Link current = find(d);
        //dugum bulunduysa
        if (current != null){
            //silinecek yer bastaysa
            if (current == head) {
                //bas dugumu guncelle
                head = current.next;
                head.previous = null;
            }
            //silinecek yer sondaysa
            else if (current == tail) {
                //son dugumu guncelle
                tail = current.previous;
                tail.next = null;
            }
            //silinecek yer aradaysa
            else {
                //onceki dugumun next'ini guncelle
                current.previous.next = current.next;
                //sonraki dugumun previous'ini guncelle
                current.next.previous = current.previous;
            }
        }
    }

    public void displayForward(){
        System.out.print("Liste: (head-->tail): ");
        //baslangic dugumu (head) current olarak ayarlanir
        Link current = head;

        while (current != null){
            //dugumun degerini yazdirilir
            current.displayLink();
            current = current.next;
        }
        System.out.println("");
    }

    public void displayBackward(){
        System.out.print("Liste: (tail-->head): ");
        //baslangic dugumu (tail) current olarak ayarlanir
        Link current = tail;

        while (current != null){
            //dugumun degeri yazdirilir
            current.displayLink();
            current = current.previous;
        }
        System.out.println("");
    }

}
