public class HashTableTest {
    public static void main(String[] args) {
        MyHashTable<MyTestingClass, Student> table = new MyHashTable<>();
        
        // Add random 10000 elements
        for (int i = 0; i < 10000; i++) {
            int randomId = (int)(Math.random() * 100000);
            String randomName = "Student" + randomId;
            MyTestingClass key = new MyTestingClass(randomId, randomName);
            Student value = new Student("Name" + i, 18 + (int)(Math.random() * 5));
            table.put(key, value);
        }
        
        // Print number of elements in each bucket
        System.out.println("HashTable Statistics:");
        System.out.println("Total elements: " + table.getSize());
        System.out.println("\nBucket sizes:");
        
        int[] bucketSizes = table.getBucketSizes();
        int sum = 0;
        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;
        
        for (int i = 0; i < bucketSizes.length; i++) {
            System.out.printf("Bucket %2d: %4d elements%n", i, bucketSizes[i]);
            sum += bucketSizes[i];
            min = Math.min(min, bucketSizes[i]);
            max = Math.max(max, bucketSizes[i]);
        }
        
        double average = (double) sum / bucketSizes.length;
        double variance = 0;
        for (int size : bucketSizes) {
            variance += Math.pow(size - average, 2);
        }
        variance /= bucketSizes.length;
        
        System.out.println("\nDistribution Analysis:");
        System.out.printf("Average: %.2f%n", average);
        System.out.printf("Min: %d%n", min);
        System.out.printf("Max: %d%n", max);
        System.out.printf("Standard Deviation: %.2f%n", Math.sqrt(variance));
    }
}