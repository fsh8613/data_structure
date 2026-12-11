package Train;
class WagonNode {
    private int Id ;
    private int weight ;
    private WagonNode next ;

    public WagonNode(int Id , int weight){
        if(Id > 0)this.Id = Id ;
        else throw new IllegalArgumentException("Id must be a positive integer");
        if(weight > 0)this.weight = weight;
        else throw new IllegalArgumentException("weight must be positive");
        this.next = null;
    }


    public int getId() {
        return Id;
    }

    public WagonNode getNext() {
        return next;
    }

    public void setNext(WagonNode next) {
        this.next = next;
    }

    public int getWeight() {
        return weight;
    }

    @Override
    public String toString() {
        return "[ID: " + Id + ", Weight: " + weight + "]";
    }
}
