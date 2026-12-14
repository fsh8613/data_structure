package Train;

public class Queue {
    private LinkedList linkedList;

    // Time Complexity: O(1)
    public Queue() {linkedList = new LinkedList();}

    // Time Complexity: O(1)
    public boolean isEmpty(){
        return linkedList.isEmpty();
    }

    // Time Complexity: O(1)
    public int size(){
        return linkedList.Size();
    }

    // Time Complexity: O(1)
    public void enqueue(WagonNode w){
        if (w == null) {
            throw new IllegalArgumentException("Wagon cannot be null");
        }
        linkedList.addLast(w);
    }

    // Time Complexity: O(1)
    public WagonNode dequeue(){
            if (linkedList.isEmpty()) {
                return null;
            }

            return linkedList.removeFirst();
        }

    // Time Complexity: O(1)
    public WagonNode front(){
        if(linkedList.isEmpty()){return null;}
        return linkedList.first();
    }
    // Time Complexity: O(n)
    @Override
    public String toString() {
        return linkedList.toString();
    }

}

