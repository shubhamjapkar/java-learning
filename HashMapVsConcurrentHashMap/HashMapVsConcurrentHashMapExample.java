import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class HashMapVsConcurrentHashMapExample {
    public static void main(String[] args) throws InterruptedException {

        // ============ HashMap: not thread-safe ============
        // Concurrent put() calls from multiple threads can corrupt internal
        // structure (lost updates, infinite loops on resize in old JDKs) and
        // even throw ConcurrentModificationException if iterated while modified.
        Map<Integer, Integer> hashMap = new HashMap<>();
        runConcurrently(hashMap);
        System.out.println("HashMap size after concurrent puts (expected 1000): " + hashMap.size());

        // ============ ConcurrentHashMap: thread-safe ============
        // Internally locks only small segments/buckets instead of the whole
        // map, so multiple threads can write to different parts at once
        // without corrupting state, and without blocking every other thread.
        Map<Integer, Integer> concurrentMap = new ConcurrentHashMap<>();
        runConcurrently(concurrentMap);
        System.out.println("ConcurrentHashMap size after concurrent puts (expected 1000): " + concurrentMap.size());

        // ============ null handling ============
        // HashMap allows one null key and multiple null values.
        // ConcurrentHashMap allows neither — throws NullPointerException.
        hashMap.put(null, null);
        System.out.println("HashMap allows null key/value: ok");

        try {
            concurrentMap.put(null, 1);
        } catch (NullPointerException e) {
            System.out.println("ConcurrentHashMap rejects null key: NullPointerException");
        }

        // ============ Iteration behavior ============
        // HashMap's iterator is fail-fast: throws ConcurrentModificationException
        // if the map is structurally modified while iterating.
        // ConcurrentHashMap's iterator is weakly consistent: it won't throw,
        // and reflects updates made during iteration on a best-effort basis
        // instead of failing.
    }

    private static void runConcurrently(Map<Integer, Integer> map) throws InterruptedException {
        Runnable task = () -> {
            for (int i = 0; i < 500; i++) {
                map.put(i, i);
            }
        };
        Thread t1 = new Thread(task);
        Thread t2 = new Thread(() -> {
            for (int i = 500; i < 1000; i++) {
                map.put(i, i);
            }
        });
        t1.start();
        t2.start();
        t1.join();
        t2.join();
    }
}