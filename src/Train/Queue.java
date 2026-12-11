package Train;

public class Queue {
    private LinkedList linkedList;

    public Queue() {
        linkedList = new LinkedList();
    }

    public boolean isEmpty(){
        return linkedList.isEmpty();
    }

    public int size(){
        return linkedList.Size();
    }

    public void enqueue(WagonNode w){
        if (w == null) {
            throw new IllegalArgumentException("Wagon cannot be null");
        }
        linkedList.addLast(w);
    }

    public WagonNode dequeue(){
            if (linkedList.isEmpty()) {
                return null;
            }

            return linkedList.removeFirst();
        }

    public WagonNode front(){
        if(linkedList.isEmpty()){return null;}
        return linkedList.first();
    }
    @Override
    public String toString() {
        return linkedList.toString();
    }

}

