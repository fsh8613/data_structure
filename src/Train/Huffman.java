package Train;
import java.util.Arrays;

public class Huffman {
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
}
