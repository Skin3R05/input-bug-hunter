import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class GeorgianPhoneRule {
    private static final String COUNTRY_CODE = "+995";
    private static final char MOBILE_PREFIX = '5';
    private static final int LOCAL_LENGTH = 9;

    public List<TestCase> generateCases() {
        List<TestCase> testCases = new ArrayList<>();
        String baseLocal = "566778899";

        String oneDigitLess = baseLocal.substring(0, baseLocal.length() - 1);
        String oneDigitMore = baseLocal + "0";
        Random random = new Random();
        char randomNonFivePrefix;
        do {
            int digit = random.nextInt(10); // 0 to 9
            randomNonFivePrefix = Character.forDigit(digit, 10);
        } while (randomNonFivePrefix == MOBILE_PREFIX);

        String wrongPrefixLocal = randomNonFivePrefix + baseLocal.substring(1);
        // VALID
        testCases.add(new TestCase(
                "VALID",
                COUNTRY_CODE + baseLocal,
                "International format with " + COUNTRY_CODE + " and " + LOCAL_LENGTH + " digits"
        ));
        testCases.add(new TestCase(
                "VALID",
                "578748899",
                "Local format without country code and with " + LOCAL_LENGTH + " digits"
        ));
        testCases.add(new TestCase(
                "VALID",
                "586 37 85 94",
                "Formatted with spaces"
        ));
        testCases.add(new TestCase(
                "VALID",
                "586-37-85-94",
                "Formatted with dashes"
        ));

        // BOUNDARY CASES
        testCases.add(new TestCase(
                "BOUNDARY",
                COUNTRY_CODE + oneDigitLess,
                "One digit less (" + oneDigitLess.length() + " local digits instead of " + LOCAL_LENGTH + ")"
        ));
        testCases.add(new TestCase(
                "BOUNDARY",
                COUNTRY_CODE + oneDigitMore,
                "One digit more (" + oneDigitMore.length() + " local digits instead of " + LOCAL_LENGTH + ")"
        ));
        testCases.add(new TestCase(
                "BOUNDARY",
                COUNTRY_CODE + wrongPrefixLocal,
                "Starts with '" + wrongPrefixLocal.charAt(0) + "' instead of '" + MOBILE_PREFIX + "' with " + wrongPrefixLocal.length() + " digits"
        ));

        // INVALID
        testCases.add(new TestCase("INVALID", "+897588271649", "Invalid country code"));
        testCases.add(new TestCase("INVALID", "", "Empty value"));
        testCases.add(new TestCase("INVALID", "+995566778dac0", "Letters in value"));

        return testCases;
    }
}