package Train;
import java.util.Arrays;

public class HuffmanNode {
    private char symbol;
    private int frequency; //تعداد تکرار نماد یا مجموع فراوانی بچها
    private HuffmanNode left;
    private HuffmanNode right;
    private int order; //ترتیب ساخته شدن نود برای مدیریت فراوانی یکسان

    //کانستراکتور نود برگ
    public HuffmanNode(int frequency, char symbol, int order){
        this.frequency = frequency;
        this.symbol = symbol;
        this.order = order;
    }

    //کانستراکتور نود والد
    public HuffmanNode(int frequency, int order, HuffmanNode left, HuffmanNode right) {
        this.frequency = frequency;
        this.order = order;
        this.symbol = '\0';
        this.left = left;
        this.right = right;
    }

    //برگه یا نه
    //Time Complexity: O(1)
    public boolean isLeaf(){
        return left == null && right == null;
    }

    //گتر
    public char getSymbol() {
        return symbol;
    }

    public HuffmanNode getLeft() {
        return left;
    }

    public HuffmanNode getRight() {
        return right;
    }

    public int getOrder() {
        return order;
    }

    public int getFrequency() {
        return frequency;
    }
}
