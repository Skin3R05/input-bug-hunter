import java.util.ArrayList;
import java.util.List;

public class PasswordRule implements IInputRule {
    private static final int MIN_LENGTH = 8;
    private static final String SPECIAL_CHARS = "!@#$%^&*()-_+=?";

    @Override
    public String getRuleName() {
        return "Password";
    }

    @Override
    public List<TestCase> generateTestCases() {
        List<TestCase> testCases = new ArrayList<>();
        String validBase = "SafePass1!";

        // VALID
        addCase(testCases, "VALID", validBase,
                "Meets minimum length (" + MIN_LENGTH + "), upper, lower, digit, and symbol");
        addCase(testCases, "VALID", "Str0ng#Key2026",
                "Longer valid password with multiple digits and symbol");

        // BOUNDARY
        String oneCharShort = validBase.substring(0, validBase.length() - 1);
        addCase(testCases, "BOUNDARY", oneCharShort,
                "One character shorter than minimum (" + oneCharShort.length() + " vs " + MIN_LENGTH + ")");
        addCase(testCases, "BOUNDARY", "Abcdefg1",
                "Exact length (" + MIN_LENGTH + ") with no special character");
        addCase(testCases, "BOUNDARY", "abcdefgh1!",
                "Exact length (" + MIN_LENGTH + ") with no uppercase letter");

        // INVALID
        addCase(testCases, "INVALID", "", "Empty password");
        addCase(testCases, "INVALID", "alllowercase!", "Only lowercase and symbol, no digit or uppercase");
        addCase(testCases, "INVALID", "12345678", "Only digits, no letters or symbol");

        return testCases;
    }

    private void addCase(List<TestCase> testCases, String category, String value, String description) {
        String enrichedNote = description + " [matchesRule=" + matchesRule(value) + "]";
        testCases.add(new TestCase(category, value, enrichedNote));
    }

    private boolean matchesRule(String input) {
        if (input == null || input.length() < MIN_LENGTH) {
            return false;
        }

        boolean hasUpper = false;
        boolean hasLower = false;
        boolean hasDigit = false;
        boolean hasSpecial = false;

        for (int i = 0; i < input.length(); i++) {
            char c = input.charAt(i);
            if (Character.isUpperCase(c)) {
                hasUpper = true;
            } else if (Character.isLowerCase(c)) {
                hasLower = true;
            } else if (Character.isDigit(c)) {
                hasDigit = true;
            } else if (SPECIAL_CHARS.indexOf(c) >= 0) {
                hasSpecial = true;
            }
        }

        return hasUpper && hasLower && hasDigit && hasSpecial;
    }
}