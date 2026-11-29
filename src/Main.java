import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        GeorgianPhoneRule georgianPhoneRule = new GeorgianPhoneRule();
        List<TestCase> testCases = georgianPhoneRule.generateCases();

        System.out.println("Georgian Phone number test cases. Total test cases: " + testCases.size());
        for (TestCase testCase : testCases) {
            System.out.println(testCase.toString());
        }
    }
}
