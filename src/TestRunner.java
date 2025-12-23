public class TestRunner {

    public static void runLoginTests() {

        TestCase[] testCases = {
            new TestCase("TC01 - Empty Username", "", "admin123", false),
            new TestCase("TC02 - Empty Password", "admin", "", false),
            new TestCase("TC03 - Both Fields Empty", "", "", false),
            new TestCase("TC04 - Wrong Password", "admin", "wrong123", false),
            new TestCase("TC05 - Wrong Username", "user", "admin123", false),
            new TestCase("TC06 - Valid Credentials", "admin", "admin123", true)
        };

        System.out.println("====================================");
        System.out.println(" LOGIN MODULE TEST EXECUTION ");
        System.out.println("====================================");

        int passCount = 0;

        for (TestCase tc : testCases) {
            boolean actualResult = LoginService.login(
                    tc.getUsername(),
                    tc.getPassword()
            );

            if (actualResult == tc.getExpectedResult()) {
                System.out.println(tc.getTestName() + " → PASS");
                passCount++;
            } else {
                System.out.println(tc.getTestName() + " → FAIL");
            }
        }

        System.out.println("------------------------------------");
        System.out.println("Total Test Cases: " + testCases.length);
        System.out.println("Passed: " + passCount);
        System.out.println("Failed: " + (testCases.length - passCount));
    }
}

