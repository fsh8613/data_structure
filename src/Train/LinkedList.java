package Train;

class LinkedList {
    private WagonNode head ;
    private WagonNode tail;
    private int size ;
    public LinkedList(){
        head = null;
        tail = null;
        size=0 ;
    }

    public int Size(){
        return size;
    }
    public boolean isEmpty(){
        return Size()==0;
    }

    public WagonNode first(){
        return head;
    }
    public WagonNode last(){
        return tail;
    }


}
