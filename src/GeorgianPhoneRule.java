import java.util.List;
import java.util.ArrayList;

public class GeorgianPhoneRule {

    public List<TestCase> generateCases() {
        List<TestCase> testCases = new ArrayList<>();

        // VALID CASES
        testCases.add(new TestCase("VALID", "+995566778899", "Normal format with country code and 9 digits"));
        testCases.add(new TestCase("VALID", "578748899", "Normal format without country code and has 9 digits"));
        testCases.add(new TestCase("VALID", "586 37 85 94", "Normal format using spaces"));
        testCases.add(new TestCase("VALID", "586-37-85-94", "Normal format using dashes"));

        // BOUNDARY CASES
        testCases.add(new TestCase("BOUNDARY", "+99556677889", "One digit less"));
        testCases.add(new TestCase("BOUNDARY", "+9955667788903", "One digit More"));
        testCases.add(new TestCase("BOUNDARY", "+995766778890", "Starts with 7 instead of 5"));

        // INVALID
        testCases.add(new TestCase("INVALID", "+897588271649", "Invalid country code"));
        testCases.add(new TestCase("INVALID", "", "Empty value"));
        testCases.add(new TestCase("INVALID", "+995566778dac0", "Letters in value"));

        return testCases;
    }
}
