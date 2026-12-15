package Train;

public class TUI {
    private static final String DEFAULT_COLOR = "\u001B[38;2;200;162;200m";
    private static final String RED = "\u001B[31m";
    private static final String GREEN = "\u001B[32m";
    private static final String YELLOW = "\u001B[33m";
    private static final String MAGENTA = "\u001B[35m";
    private static final String CYAN = "\u001B[36m";

    // Time Complexity: O(n), n = length of the input text
    public static  void RedColor(String text) {
        System.out.println(RED + text + DEFAULT_COLOR);
    }
    // Time Complexity: O(n), n = length of the input text
    public static void GreenColor(String text) {
        System.out.println(GREEN + text + DEFAULT_COLOR);
    }
    // Time Complexity: O(n), n = length of the input text
    public static  void CyanColor(String text) {
        System.out.println(CYAN + text + DEFAULT_COLOR);
    }
    // Time Complexity: O(n), n = length of the input text
    public static void MagentaColor(String text) {
        System.out.println(MAGENTA + text + DEFAULT_COLOR);
    }
    // Time Complexity: O(n), n = length of the input text
    public static void YellowColor(String text) {
        System.out.println(YELLOW + text + DEFAULT_COLOR);
    }
}
