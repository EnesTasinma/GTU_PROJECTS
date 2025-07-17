// Main class to run various unit tests for GTUHashMap and related classes.
public class GTUTests {
    public static void main(String[] args) {
        // Create a test framework instance.
        GTUTestFramework tester = new GTUTestFramework();

        // Test GTUHashMap Rehashing
        GTUHashMap<String, Integer> map = new GTUHashMap<>();
        
        // Insert 50 key-value pairs to trigger rehashing.
        for (int i = 0; i < 50; i++) {
            map.put("key" + i, i);
        }

        // Print the internal statistics of the hash map after rehashing.
        map.printStats();

        // Validate that the size is correctly updated after rehashing.
        tester.assertEquals(50, map.size(), "Test Map Size After Rehash");
        
        // Check if a key that should be present after rehashing is correctly found.
        tester.assertTrue(map.containsKey("key49"), "Test Map Contains After Rehash");
        
        // Validate the correct value retrieval for an existing key.
        tester.assertEquals(49, map.get("key49"), "Test Map Get After Rehash");
        
        // Intentionally failing test to check framework's failure handling.
        tester.assertEquals(48, map.get("key49"), "Test Map Get After Rehash (Intentional Fail)");

        // Print the overall test results.
        tester.printResults();
    }
}
