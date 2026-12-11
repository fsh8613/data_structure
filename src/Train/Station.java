package Train;

public class Station {
    private Queue inputQueue;
    private Queue outputQueue;
    private Stack stack;
    private String eventLog;
    private int[] usedIds;
    private int capacity;
    private int idCount ;

    //کانستراکتور
    public Station(int m, int W) {
        inputQueue = new Queue();
        outputQueue = new Queue();
        stack = new Stack(m, W);

        eventLog = "";
        capacity = 100;
        usedIds = new int[capacity];
        idCount = 0;
    }

    public boolean find(int id) {
//چک کردن صف ورودی
        WagonNode current = inputQueue.front();
        int index = 1;

        while (current != null) {
            if (current.getId() == id) {
                System.out.println("Found in Input Queue");
                System.out.println("Position: " + index);
                System.out.println("Weight: " + current.getWeight());
                return true;
            }
            current = current.getNext();
            index++;
        }

        // استک
        current = stack.peek();
        index = 1;

        while (current != null) {
            if (current.getId() == id) {
                System.out.println("Found in Stack");
                System.out.println("Position: " + index);
                System.out.println("Weight: " + current.getWeight());
                return true;
            }
            current = current.getNext();
            index++;
        }
        // صف خروجی
        current = outputQueue.front();
        index = 1;
        while (current != null) {
            if (current.getId() == id) {
                System.out.println("Found in Output Queue");
                 System.out.println("Position: " + index);
                System.out.println("Weight: " + current.getWeight());
                return true;
            }
            current = current.getNext();
            index++;
        }
        System.out.println("Wagon not found!");
        return false;
    }

    public boolean isUsedId(int id) {
       for(int i = 0; i < idCount; i++){
           if(usedIds[i]==id){
               return true;
           }
       }
       return false;
    }



    public void enqueue(int id , int weight){
        if( weight>0 && id>0  && !isUsedId(id) ){
            if(idCount == capacity){
                capacity *= 2;
                int[] newArray = new int[capacity ];
                for(int i = 0; i < idCount; i++){
                    newArray[i] = usedIds[i];
                }
                usedIds = newArray;
            }
            WagonNode w = new WagonNode(id , weight);
            inputQueue.enqueue(w);
            usedIds[idCount] = id ;
            idCount++;
            eventLog += "A";
        }
        else eventLog += "F";
        return;
    }

    public  void push(){
       if(inputQueue.front() != null && stack.canPush(inputQueue.front()) ) {
           WagonNode w = inputQueue.front();
           inputQueue.dequeue();
           stack.push(w);
           eventLog += "B";
           return;
       }
       eventLog += "F";
       return;
    }

    public  void pop() {
        if (stack.peek() != null) {
            WagonNode w = stack.peek();
            stack.pop();
            outputQueue.enqueue(w);
            eventLog += "C";
            return;
        }
        eventLog += "F";
        return;
    }

    public void bypass(){
        if(inputQueue.front() != null){
            WagonNode w = inputQueue.front();
            inputQueue.dequeue();
            outputQueue.enqueue(w);
            eventLog += "D";
            return;
        }
        eventLog += "F";
        return;

    }

    public void dequeue(){
        if(outputQueue.front() != null){
            outputQueue.dequeue();
            eventLog += "E";
            return;
        }
        eventLog += "F";
        return;
    }

    public void display() {

        // Input Queue
        System.out.println("Input Queue: " + inputQueue.toString());
        System.out.println("Input Queue Size: " + inputQueue.size());

        if (inputQueue.front() != null)
            System.out.println("Input Queue First: " + inputQueue.front());
        else
            System.out.println("Input Queue First: Empty");


        // Stack
        System.out.println("\nStack: " + stack.toString());
        System.out.println("Stack Size: " + stack.size());

        if (stack.peek() != null)
            System.out.println("Stack Top: " + stack.peek());
        else
            System.out.println("Stack Top: Empty");

        System.out.println("Current Weight: " + stack.getCurrentWeight());

        System.out.println("Remaining Count Capacity: "
                + (stack.getMaxCapacity() - stack.size()));

        System.out.println("Remaining Weight Capacity: "
                + (stack.getMaxWeight() - stack.getCurrentWeight()));


        // Output Queue
        System.out.println("\nOutput Queue: " + outputQueue.toString());
        System.out.println("Output Queue Size: " + outputQueue.size());

        if (outputQueue.front() != null)
            System.out.println("Output Queue First: " + outputQueue.front());
        else
            System.out.println("Output Queue First: Empty");

    }


}
