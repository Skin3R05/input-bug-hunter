import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class GeorgianPhoneRule implements IInputRule{
    private static final String COUNTRY_CODE = "+995";
    private static final char MOBILE_PREFIX = '5';
    private static final int LOCAL_LENGTH = 9;

    public List<TestCase> generateTestCases() {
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

    private void addCase(List<TestCase> testCases, String category, String value, String description) {
        String enrichedNote = description + " [matchesRule=" + matchesRule(value) + "]";
        testCases.add(new TestCase(category, value, enrichedNote));
    }

    private boolean matchesRule(String input) {
        if (input == null) {
            return false;
        }

        String normalized = input.trim().replace(" ", "").replace("-", "");
        if (normalized.isEmpty()) {
            return false;
        }

        String localPart;
        if (normalized.startsWith("+")) {
            if (!normalized.startsWith(COUNTRY_CODE)) {
                return false;
            }
            localPart = normalized.substring(COUNTRY_CODE.length());
        } else {
            localPart = normalized;
        }

        if (localPart.length() != LOCAL_LENGTH) {
            return false;
        }
        if (localPart.charAt(0) != MOBILE_PREFIX) {
            return false;
        }

        return isAllDigits(localPart);
    }

    private boolean isAllDigits(String value) {
        if (value == null || value.isEmpty()) {
            return false;
        }
        for (int i = 0; i < value.length(); i++) {
            if (!Character.isDigit(value.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    @Override
    public  String getRuleName() {
        return "Georgian Mobile Phone";
    }
}