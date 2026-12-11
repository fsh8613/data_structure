package Train;

public class Stack {
    private LinkedList list;
    private int maxCapacity;
    private int maxWeight;
    private int currentWeight; //حداکثر وزن فعلی واگون ها

    // کانستراکتور
    public Stack(int capacity, int weight){
        if (capacity <= 0 || weight <= 0){throw new IllegalArgumentException("Capacity and weight must be positive");}
        else {
            maxCapacity = capacity;
            maxWeight = weight;
            currentWeight = 0;
            list = new LinkedList();
        }
    }

    public int getCurrentWeight(){
        return currentWeight;
    }
    public int getMaxCapacity() {
        return maxCapacity;
    }

    public int getMaxWeight() {
        return maxWeight;
    }

    public boolean canPush(WagonNode node){
        if(node == null)
            return false;

        if(list.Size() >= maxCapacity)
            return false;

        if(node.getWeight() > maxWeight - currentWeight)
            return false;

        return true;
    }

    public boolean push(WagonNode node){
        if(!canPush(node))
            return false;

        list.addFirst(node);
        currentWeight += node.getWeight();
        return true;
    }

    public WagonNode pop(){
        if(list.isEmpty())
            return null;

        WagonNode node = list.first();
        currentWeight -= node.getWeight();
        list.removeFirst();
        return node;
    }

    public WagonNode peek(){
        if(list.isEmpty())
            return null;

        return list.first();
    }

    public boolean isEmpty(){
        return list.isEmpty();
    }

    public int size(){
        return list.Size();
    }

    @Override
    public String toString() {
        return list.toString();
    }

}
