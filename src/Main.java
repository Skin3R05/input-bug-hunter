import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<IInputRule> rules = List.of(
                new GeorgianPhoneRule(),
                new PasswordRule()
        );

        int totalCases = 0;

        for (IInputRule rule : rules) {
            List<TestCase> testCases = rule.generateTestCases();
            totalCases += testCases.size();

            System.out.println(rule.getRuleName() + " (" + testCases.size() + " cases)");
            for (TestCase testCase : testCases) {
                System.out.println(testCase.toString());
            }
            System.out.println();
        }

        System.out.println("Total test cases across all rules: " + totalCases);
    }
}