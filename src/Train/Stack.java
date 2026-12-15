package Train;

public class Stack {
    private LinkedList list;
    private int maxCapacity;
    private int maxWeight;
    private int currentWeight; //حداکثر وزن فعلی واگون ها

    // کانستراکتور
    // Time Complexity: O(1)
    public Stack(int capacity, int weight){
        if (capacity <= 0 || weight <= 0){throw new IllegalArgumentException("Capacity and weight must be positive");}
        else {
            maxCapacity = capacity;
            maxWeight = weight;
            currentWeight = 0;
            list = new LinkedList();
        }
    }
    // Time Complexity: O(1)
    public int getCurrentWeight(){
        return currentWeight;
    }

    // Time Complexity: O(1)
    public int getMaxCapacity() {
        return maxCapacity;
    }

    // Time Complexity: O(1)
    public int getMaxWeight() {
        return maxWeight;
    }

    //Time Complexity: O(1)
    public boolean canPush(WagonNode node){
        if(node == null)
            return false;

        if(list.Size() >= maxCapacity)
            return false;

        if(node.getWeight() > maxWeight - currentWeight)
            return false;

        return true;
    }

    //Time Complexity: O(1)
    public boolean push(WagonNode node){
        if(!canPush(node))
            return false;

        list.addFirst(node);
        currentWeight += node.getWeight();
        return true;
    }

    //Time Complexity: O(1)
    public WagonNode pop(){
        if(list.isEmpty())
            return null;

        WagonNode node = list.first();
        currentWeight -= node.getWeight();
        list.removeFirst();
        return node;
    }

    //Time Complexity: O(1)
    public WagonNode peek(){
        if(list.isEmpty())
            return null;

        return list.first();
    }

    //Time Complexity: O(1)
    public boolean isEmpty(){
        return list.isEmpty();
    }

    //Time Complexity: O(1)
    public int size(){
        return list.Size();
    }

    //Time Complexity: O(n) , n: Number of current wagon in the stack
    @Override
    public String toString() {
        return list.toString();
    }

}
