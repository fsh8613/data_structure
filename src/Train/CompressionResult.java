package Train;

public class CompressionResult {
    private String binary;
    private HuffmanNode root;
    private String[] codes;
    private int bitCount;
    private Double compressionRatio;
    private Double reductionPercentage;
    //Time Complexity: O(1)
    public CompressionResult(String binary, HuffmanNode root, String[] codes, int bitCount, Double compressionRatio, Double reductionPercentage) {
        this.binary = binary;
        this.root = root;
        this.codes = codes;
        this.bitCount = bitCount;
        this.compressionRatio = compressionRatio;
        this.reductionPercentage = reductionPercentage;
    }
    //Time Complexity: O(1)
    public String getBinary() {
        return binary;
    }
    //Time Complexity: O(1)
    public HuffmanNode getRoot() {
        return root;
    }
    //Time Complexity: O(1)
    public String[] getCodes() {
        return codes;
    }
    //Time Complexity: O(1)
    public int getBitCount() {
        return bitCount;
    }
    //Time Complexity: O(1)
    public Double getCompressionRatio() {
        return compressionRatio;
    }
    //Time Complexity: O(1)
    public Double getReductionPercentage() {
        return reductionPercentage;
    }


}
