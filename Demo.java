// Coach demonstration. A mirrored wheel command should fail the check.
public class Demo {
    static final int LEFT = 1;
    static final int RIGHT = 1;

    public static void main(String[] args) {
        System.out.println(LEFT == 1 && RIGHT == 1
            ? "PASS - both sides forward" : "FAIL - check drive direction");
    }
}
