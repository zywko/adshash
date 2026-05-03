import java.util.Random;

public class TestMain {
    public static void main(String[] args) {
        MyHashTable<MyTestingClass, Student> table = new MyHashTable<>();
        Random rand = new Random();
        String[] names = {"Alice", "Bob", "Charlie", "Diana", "Eve"};

        for (int i = 0; i < 10000; i++) {
            MyTestingClass key = new MyTestingClass(
                rand.nextInt(100000),
                names[rand.nextInt(names.length)]
            );
            Student value = new Student("Student" + i, rand.nextInt(100));
            table.put(key, value);
        }

        System.out.println("Bucket distribution:");
        table.printBucketSizes();
    }
}
