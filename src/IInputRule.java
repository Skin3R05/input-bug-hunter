import java.util.List;

public interface IInputRule {
    String getRuleName();
    List<TestCase> generateTestCases();
}
