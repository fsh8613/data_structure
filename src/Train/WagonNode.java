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



}
