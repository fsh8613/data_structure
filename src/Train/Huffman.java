package Train;
import java.util.Arrays;

public class Huffman {

    String[] codes = new String[6];

    //Time Complexity: O(n) , n: number of character in the event log
    public int[] countFrequency(String log){
        int[] frequency = new int[6];
        for(int i=0; i<log.length(); i++){
            char c = log.charAt(i);
            if (c < 'A' || c > 'F') {
                throw new IllegalArgumentException("Invalid event symbol");
            }
            int index = c - 'A';
            frequency[index]++;
        }
        return frequency;
    }

    //Time Complexity: O(1)
    public HuffmanNode[] createLeafNodes(int[] frequency){
        HuffmanNode[] h = new HuffmanNode[6];
        int count = 0;

        for(int i=0; i<6; i++){
            if(frequency[i] > 0) {
                h[count] = new HuffmanNode(frequency[i], (char) ('A' + i), i);
                count++;
            }
        }
        return Arrays.copyOf(h, count);
    }

    //Time Complexity: O(n) , n: number of valid nodes in the array
    public int findMinIndex(HuffmanNode[] nodes, int size) {
        if (size == 0) {
            return -1;
        }

        int minIndex = 0;

        for (int i = 1; i < size; i++) {
            if (nodes[i].getFrequency() < nodes[minIndex].getFrequency()) {
                minIndex = i;
            } else if (nodes[i].getFrequency() == nodes[minIndex].getFrequency()) {
                if (nodes[i].getOrder() < nodes[minIndex].getOrder()) {
                    minIndex = i;
                }
            }
        }

        return minIndex;
    }

    //Time Complexity: O(n) , n: number of valid nodes in the array
    public HuffmanNode removeMin(HuffmanNode[] nodes, int size) {

        if (size == 0) {
            return null;
        }

        int index = findMinIndex(nodes, size);

        HuffmanNode min = nodes[index];

        for (int i = index + 1; i < size; i++) {
            nodes[i - 1] = nodes[i];
        }

        nodes[size - 1] = null;

        return min;
    }

    //Time Complexity: O(n^2) , n: number of initial huffman nodes
    public HuffmanNode buildTree(HuffmanNode[] nodes) {

        int size = nodes.length;
        int order = 6;

        if (size == 0) {
            return null;
        }

        while (size > 1) {

            HuffmanNode left = removeMin(nodes, size);
            size--;

            HuffmanNode right = removeMin(nodes, size);
            size--;

            int totalFrequency = left.getFrequency()
                    + right.getFrequency();

            HuffmanNode parent = new HuffmanNode(
                    totalFrequency, order, left, right
            );

            order++;

            nodes[size] = parent;
            size++;

            System.out.println("Left: " + left.getFrequency() + " | Order: " + left.getOrder());
            System.out.println("Right: " + right.getFrequency() + " | Order: " + right.getOrder());
            System.out.println("Total Frequency: " + totalFrequency);
            System.out.println("Remaining Trees: " + size);
        }

        return nodes[0];
    }

    //هر حرف به باینری تبدیل
    //Time Complexity: O(n^2) , n: Number of nodes in the Huffman Tree
    public void generateCodes(HuffmanNode node, String code, String[] codes){
        if(node == null)
            return;

        if(node.isLeaf()){
            int index = node.getSymbol() - 'A';
            codes[index] = code.isEmpty() ? "0" : code;
            return;
        }

        generateCodes(node.getLeft(), code + "0", codes);
        generateCodes(node.getRight(), code + "1", codes);
    }

    //تبدیل لاگ به باینری
    //Time Complexity: O(n) , n: Number of characters in the input log.
    public String encode(String log, String[] codes){
        if (log == null || codes == null || codes.length < 6) {
            throw new IllegalArgumentException("Invalid input");
        }

        StringBuilder result = new StringBuilder();
        for(int i=0; i<log.length(); i++){
            char c = log.charAt(i);
            int index = c - 'A';
            if(c < 'A' || c > 'F') {
                throw new IllegalArgumentException("Invalid event symbol");
            }

            String binaryCode = codes[index];
            if(codes[index] == null){
                throw new IllegalArgumentException("Code not found");
            }

            result.append(binaryCode);
        }
        return result.toString();
    }

    //بازگشت باینری به لاگ
    //Time Complexity: O(n) , n: Number of bits in the binary input.
    public String decode(String binary, HuffmanNode root){
        StringBuilder result = new StringBuilder();
        if(binary == null) {
            throw new IllegalArgumentException("Binary input cannot be null");
        }

        if(root == null) {
            if(binary.isEmpty()) {
                return "";
            }
            throw new IllegalArgumentException("Cannot decode without Huffman tree");
        }

        if(root.isLeaf()) {
            for(int i=0; i<binary.length(); i++){
                if(binary.charAt(i) != '0') {
                    throw new IllegalArgumentException("Invalid binary input");
                }
                result.append(root.getSymbol());
            }
            return result.toString();
        }

        HuffmanNode current = root;
        for(int i = 0; i < binary.length(); i++) {
            if(binary.charAt(i) != '0' && binary.charAt(i) != '1') {
                throw new IllegalArgumentException("Invalid binary input");
            }

            if(binary.charAt(i) == '0') {
                current = current.getLeft();
            }else{
                current = current.getRight();
            }

            if(current == null) {
                throw new IllegalArgumentException("Invalid binary input");
            }

            if(current.isLeaf()) {
                result.append(current.getSymbol());
                current = root;
            }
        }
        if(current != root) {
            throw new IllegalArgumentException("Incomplete binary input");
        }

        return result.toString();
    }

    //Time Complexity: O(n) , n: Number of characters in the input log.
    public CompressionResult compress(String log){

        //اگه لاگ نال بود
        if(log == null){
            throw new IllegalArgumentException("Log cannot be null");
        }

        //چک کردن خالی بودن لاگ
        if(log.isEmpty()){
            return new CompressionResult(
                    "",
                    null,
                    new String[6],
                    0,
                    null,
                    null
            );
        }

        int[] frequency = countFrequency(log);
        HuffmanNode[] nodes = createLeafNodes(frequency);
        HuffmanNode root = buildTree(nodes);
        String[] codes = new String[6];
        generateCodes(root, "", codes);
        String binary = encode(log, codes);

        //درستی سنجی دیکد و اینکد
        if (!log.equals(decode(binary, root))) {
            throw new IllegalStateException("Huffman verification failed");
        }

        int bitCount = binary.length();
        long originalBits = 3L * log.length();
        // ریت فشرده سازی
        double compressionRatio = (double) bitCount / originalBits;
        //درصد کاهش حجم
        double reductionPercentage = (1 - compressionRatio) * 100;

        return new CompressionResult(
                binary,
                root,
                codes,
                bitCount,
                compressionRatio,
                reductionPercentage
        );
    }

    //Time Complexity: O(n²) , n: Number of nodes in the Huffman Tree.
    public void printTree(HuffmanNode node, String indent, String edge) {

        if (node == null) {
            return;
        }

        if (node.isLeaf()) {
            System.out.println(indent + edge
                    + node.getSymbol() + ": " + node.getFrequency());
        } else {
            System.out.println(indent + edge + node.getFrequency());
        }

        printTree(node.getLeft(), indent + "    ", "0 -> ");
        printTree(node.getRight(), indent + "    ", "1 -> ");
    }
}
