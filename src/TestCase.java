public class TestCase {
    private String testName;
    private String username;
    private String password;
    private boolean expectedResult;

    public TestCase(String testName, String username, String password, boolean expectedResult) {
        this.testName = testName;
        this.username = username;
        this.password = password;
        this.expectedResult = expectedResult;
    }

    public String getTestName() {
        return testName;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public boolean getExpectedResult() {
        return expectedResult;
    }
}
