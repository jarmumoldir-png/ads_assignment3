public class BSTTest {
    public static void main(String[] args) {
        BST<Integer, String> tree = new BST<>();
        
        // Test put
        tree.put(5, "five");
        tree.put(3, "three");
        tree.put(7, "seven");
        tree.put(2, "two");
        tree.put(4, "four");
        tree.put(6, "six");
        tree.put(8, "eight");
        
        // Test size
        System.out.println("Tree size: " + tree.size());
        
        // Test get
        System.out.println("Get key 5: " + tree.get(5));
        System.out.println("Get key 3: " + tree.get(3));
        
        // Test iteration
        System.out.println("\nIn-order traversal:");
        for (BST<Integer, String>.Entry elem : tree) {
            System.out.println("key is " + elem.getKey() + " and value is " + elem.getValue());
        }
        
        // Test delete
        System.out.println("\nDeleting key 5...");
        tree.delete(5);
        System.out.println("Tree size after deletion: " + tree.size());
        
        System.out.println("\nIn-order traversal after deletion:");
        for (BST<Integer, String>.Entry elem : tree) {
            System.out.println("key is " + elem.getKey() + " and value is " + elem.getValue());
        }
        
        // Test update
        System.out.println("\nUpdating key 7...");
        tree.put(7, "seven-updated");
        System.out.println("Get key 7: " + tree.get(7));
    }
}