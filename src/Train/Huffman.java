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

}
