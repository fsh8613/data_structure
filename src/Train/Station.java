package Train;

public class Station {
    private Queue inputQueue;
    private Queue outputQueue;
    private Stack stack;
    private StringBuilder eventLog;
    private int[] usedIds;
    private int capacity;
    private int idCount ;




    //کانستراکتور
    // Time Complexity: O(1)
    public Station(int m, int W) {
        inputQueue = new Queue();
        outputQueue = new Queue();
        stack = new Stack(m, W);
        eventLog =  new StringBuilder();
        capacity = 100;
        usedIds = new int[capacity];
        idCount = 0;
    }

    // Time Complexity: O(n) , n = number of current wagons
    public boolean find(int id) {
//چک کردن صف ورودی
        WagonNode current = inputQueue.front();
        int index = 1;

        while (current != null) {
            if (current.getId() == id) {
               TUI.GreenColor("Found in Input Queue");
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
                TUI.GreenColor("Found in Stack");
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
               TUI.GreenColor("Found in Output Queue");
                 System.out.println("Position: " + index);
                System.out.println("Weight: " + current.getWeight());
                return true;
            }
            current = current.getNext();
            index++;
        }
        TUI.YellowColor("Wagon not found!");
        return false;
    }

    // Time Complexity: O(n) ,  n = number of registered IDs
    public boolean isUsedId(int id) {
       for(int i = 0; i < idCount; i++){
           if(usedIds[i]==id){
               return true;
           }
       }
       return false;
    }


    // Amortized Time Complexity: O(n) , n = number of registered IDs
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
            eventLog.append('A');
            return;
        }
        if (id <= 0)
            TUI.RedColor("Error: Invalid ID");
        else if (weight <= 0)
            TUI.RedColor("Error: Invalid weight");
        else
            TUI.RedColor("Error: Duplicate ID");

        eventLog.append('F');
        return;
    }


    // Amortized Time Complexity: O(1)
    public  void push(){
       if(inputQueue.front() != null && stack.canPush(inputQueue.front()) ) {
           WagonNode w = inputQueue.front();
           inputQueue.dequeue();
           stack.push(w);
           eventLog.append('B');
           return;
       }
        if (inputQueue.isEmpty())
            TUI.RedColor("Error: Input queue is empty");

        else if (stack.size() >= stack.getMaxCapacity())
            TUI.RedColor("Error: Stack is full");

        else
            TUI.RedColor("Error: Stack weight limit exceeded");

        eventLog.append('F');
        return;
    }

    //Amortized Time Complexity: O(1)
    public  void pop() {
        if (stack.peek() != null) {
            WagonNode w = stack.peek();
            stack.pop();
            outputQueue.enqueue(w);
            eventLog.append('C');
            return;
        }
        TUI.RedColor("Error: Stack is empty");
        eventLog.append('F');
        return;
    }
    // Amortized Time Complexity: O(1)
    public void bypass(){
        if(inputQueue.front() != null){
            WagonNode w = inputQueue.front();
            inputQueue.dequeue();
            outputQueue.enqueue(w);
            eventLog.append('D');
            return;
        }
        TUI.RedColor("Error: input queue is empty");
        eventLog.append('F');
        return;

    }

    // Amortized Time Complexity: O(1)
    public void dequeue(){
        if(outputQueue.front() != null){
            outputQueue.dequeue();
            eventLog.append('E');
            return;
        }
        TUI.RedColor("Error: output queue is empty");
        eventLog.append('F');
        return;
    }

    // Time Complexity: O(n) , n = total number of wagons in the station
    public void display() {
        // Input Queue
        System.out.print("Input Queue: ");
        TUI.CyanColor(inputQueue.toString());
        System.out.println("Input Queue Size: " + inputQueue.size());

        if (inputQueue.front() != null) {
            System.out.print("Input Queue First: ");
            TUI.CyanColor(inputQueue.front().toString());
        }
        else
            TUI.YellowColor("Input Queue First: Empty");


        // Stack
        System.out.print("\nStack: " );
        TUI.CyanColor(stack.toString());
        System.out.println("Stack Size: " + stack.size());

        if (stack.peek() != null) {
            System.out.print("Stack Top: ");
            TUI.CyanColor(stack.peek().toString());
        }

        else
            TUI.YellowColor("Stack Top: Empty");

        System.out.println("Current Weight: " + stack.getCurrentWeight());

        System.out.println("Remaining Count Capacity: "
                + (stack.getMaxCapacity() - stack.size()));

        System.out.println("Remaining Weight Capacity: "
                + (stack.getMaxWeight() - stack.getCurrentWeight()));


        // Output Queue
        System.out.print("\nOutput Queue: " );
        TUI.CyanColor(outputQueue.toString());
        System.out.println("Output Queue Size: " + outputQueue.size());

        if (outputQueue.front() != null) {
            System.out.print("Output Queue First: ");
            TUI.CyanColor(outputQueue.front().toString());
        }
        else
            TUI.YellowColor("Output Queue First: Empty");

    }

    // Time Complexity: O(1)
    public void help() {
        System.out.println("ENQ id weight");
        System.out.println("  Add a new wagon to the Input Queue.");

        System.out.println("PUSH");
        System.out.println("  Move the first wagon from Input Queue to Stack.");

        System.out.println("POP");
        System.out.println("  Move the top wagon from Stack to Output Queue.");

        System.out.println("BYPASS");
        System.out.println("  Move the first wagon from Input Queue directly to Output Queue.");

        System.out.println("DEQ");
        System.out.println("  Remove the first wagon from Output Queue.");

        System.out.println("FIND id");
        System.out.println("  Search for a wagon by its ID.");

        System.out.println("SHOW");
        System.out.println("  Display the current Station status.");

        System.out.println("COMPRESS");
        System.out.println("  Compress the event log using Huffman Coding.");

        System.out.println("HELP");
        System.out.println("  Display this help message.");

        System.out.println("EXIT");
        System.out.println("  Exit the program.");

    }
    // Time Complexity: O(n) , n = length of event log
    public String getEventLog() {
        return eventLog.toString();
    }

    // Time Complexity: O(n) , n = total number of wagons in the station
    public boolean exit(){
        while (inputQueue.front() != null) {
            inputQueue.dequeue();
        }
        while (stack.peek() != null) {
           stack.pop();
        }
        while (outputQueue.front() != null) {
            outputQueue.dequeue();
        }
        return true;
    }
    // Time Complexity: O(n) , n = length of event log
    public void compress() {

        Huffman huffman = new Huffman();

        String log = getEventLog();

        CompressionResult result = huffman.compress(log);

        System.out.println("Original Log: " + log);

        System.out.println("Huffman Tree:");

        if (result.getRoot() == null) {
            TUI.YellowColor("Empty Tree");
        } else {
            huffman.printTree(result.getRoot(), "", "");
        }

        System.out.println("Huffman Codes:");

        String[] codes = result.getCodes();

        for (int i = 0; i < codes.length; i++) {
            if (codes[i] != null) {
                System.out.println((char) ('A' + i) + ": " + codes[i]);
            }
        }


        System.out.println("Encoded Log: " + result.getBinary());

        String decoded = huffman.decode(result.getBinary(), result.getRoot());

        System.out.println("Decoded Log: " + decoded);


        System.out.println("Verification: " + log.equals(decoded));


        System.out.println("Original Bits: " + (3L * log.length()));
        System.out.println("Compressed Bits: " + result.getBitCount());

        if (result.getCompressionRatio() == null) {
            System.out.println("Compression Ratio: N/A");
            System.out.println("Reduction Percentage: N/A");
        } else {
            System.out.println("Compression Ratio: "
                    + result.getCompressionRatio());

            System.out.println("Reduction Percentage: "
                    + result.getReductionPercentage() + "%");
        }
    }

    // Amortized Time Complexity: O(1)
    public void recordFailure() {
        eventLog.append('F');
    }

}
