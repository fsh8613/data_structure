package Train;

public class CompressionResult {
    private String binary;
    private HuffmanNode root;
    private String[] codes;
    private int bitCount;
    private Double compressionRatio;
    private Double reductionPercentage;

    public CompressionResult(String binary, HuffmanNode root, String[] codes, int bitCount, Double compressionRatio, Double reductionPercentage) {
        this.binary = binary;
        this.root = root;
        this.codes = codes;
        this.bitCount = bitCount;
        this.compressionRatio = compressionRatio;
        this.reductionPercentage = reductionPercentage;
    }

    public String getBinary() {
        return binary;
    }

    public HuffmanNode getRoot() {
        return root;
    }

    public String[] getCodes() {
        return codes;
    }

    public int getBitCount() {
        return bitCount;
    }

    public Double getCompressionRatio() {
        return compressionRatio;
    }

    public Double getReductionPercentage() {
        return reductionPercentage;
    }


}
