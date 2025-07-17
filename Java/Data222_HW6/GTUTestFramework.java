// A simple testing framework for running unit tests.
public class GTUTestFramework {
    // List to keep track of failed test cases.
    private MyList<String> failedTests = new MyList<>();
    // Counter to keep track of the total number of tests.
    private int totalTests = 0;

    // Checks if the expected and actual values are equal.
    // If not, the test is marked as failed.
    public void assertEquals(Object expected, Object actual, String testName) {
        totalTests++;
        // If the values are not equal, record the failure.
        if (!expected.equals(actual)) {
            failedTests.add(testName + " - Expected: " + expected + ", but got: " + actual);
        }
    }

    // Checks if a condition is true.
    // If not, the test is marked as failed.
    public void assertTrue(boolean condition, String testName) {
        totalTests++;
        // If the condition is false, record the failure.
        if (!condition) {
            failedTests.add(testName + " - Expected condition to be true, but it was false");
        }
    }

    // Checks if a condition is false.
    // If not, the test is marked as failed.
    public void assertFalse(boolean condition, String testName) {
        totalTests++;
        // If the condition is true, record the failure.
        if (condition) {
            failedTests.add(testName + " - Expected condition to be false, but it was true");
        }
    }

    // Prints the results of all the tests.
    public void printResults() {
        System.out.println("\n===== Test Results =====");
        // If no tests failed, print a success message.
        if (failedTests.isEmpty()) {
            System.out.println("All " + totalTests + " tests passed! 🎉");
        } else {
            // If there are failures, print each failed test.
            System.out.println(failedTests.size() + " out of " + totalTests + " tests failed:");
            for (int i = 0; i < failedTests.size(); i++) {
                System.out.println("❌ " + failedTests.get(i));
            }
        }
        System.out.println("========================\n");
    }
}
