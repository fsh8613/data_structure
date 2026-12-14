package Train;
class WagonNode {
    private int Id ;
    private int weight ;
    private WagonNode next ;
// Time Complexity: O(1)
    public WagonNode(int Id , int weight){
        if(Id > 0)this.Id = Id ;
        else throw new IllegalArgumentException("Id must be a positive integer");
        if(weight > 0)this.weight = weight;
        else throw new IllegalArgumentException("weight must be positive");
        this.next = null;
    }

// Time Complexity: O(1)
    public int getId() {
        return Id;
    }
// Time Complexity: O(1)
    public WagonNode getNext() {
        return next;
    }
// Time Complexity: O(1)
    public void setNext(WagonNode next) {
        this.next = next;
    }
// Time Complexity: O(1)
    public int getWeight() {
        return weight;
    }
// Time Complexity: O(1)
    @Override
    public String toString() {
        return "[ID: " + Id + ", Weight: " + weight + "]";
    }
}
