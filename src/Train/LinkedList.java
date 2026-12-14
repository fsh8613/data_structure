package Train;
//ایمپورت
import javax.swing.*;
import java.net.SocketOption;
import java.net.SocketTimeoutException;
import java.sql.SQLOutput;

class LinkedList {
    private WagonNode head ;
    private WagonNode tail;
    private int size ;

    //کانستراکتور
    // Time Complexity: O(1)
    public LinkedList(){
        head = null;
        tail = null;
        size=0 ;
    }

//سایز
// Time Complexity: O(1)
    public int Size(){
        return size;
    }

//بررسی خالی بودن
// Time Complexity: O(1)
    public boolean isEmpty(){
        return Size()==0;
    }

//اولین نود
// Time Complexity: O(1)
    public WagonNode first(){
        return head;
    }

//اخرین نود
// Time Complexity: O(1)
    public WagonNode last(){
        return tail;
    }

// افزودن نود به اول لیست
// Time Complexity: O(1)
    public void addFirst(WagonNode w){
        if (w == null || w.getNext() != null) {
            throw new IllegalArgumentException("Invalid wagon node");
        }
        if(head==null) {
            head = w ;
            tail = w ;
        }
        else {
            WagonNode headSaver = head;
            head = w;
            head.setNext(headSaver);
        }
        size++;
    }

    //افزودن نود به اخر لیست
    // Time Complexity: O(1)
    public void addLast(WagonNode w) {
        if (w == null || w.getNext() != null) {
            throw new IllegalArgumentException("Invalid wagon node");
        }
        if (head == null) {
            head = w;
            tail = w;
        }
        else {
            tail.setNext(w);
            tail = w;
        }
        size++;
    }

//خارج کردن نود اول از لیست
//Time Complexity: O(1)
    public WagonNode removeFirst(){
        if(head==null)throw new IllegalArgumentException("Linked list is empty");
        else if(head.getNext()!=null) {
            WagonNode saver = head;
            head = head.getNext();
            saver.setNext(null);
            size--;
            return saver;
        }
        else {
            WagonNode saver = head;
            head = null;
            tail = null ;
            size--;
            return saver ;
        }
    }

    // Time Complexity: O(n)
    @Override
    public String toString() {

        StringBuilder result = new StringBuilder();

        WagonNode current = head;

        while (current != null) {

            result.append(current.toString());

            if (current.getNext() != null) {
                result.append(" -> ");
            }

            current = current.getNext();
        }

        return result.toString();
    }


}