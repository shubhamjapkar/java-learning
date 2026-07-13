public class EqualsExample {
    public static void main(String[] args) {

        // ============ == on primitives ============
        // Compares actual values
        int x = 5;
        int y = 5;
        System.out.println("x == y: " + (x == y)); // true

        // ============ == on objects ============
        // Compares references (memory addresses), NOT content
        String a = new String("hello");
        String b = new String("hello");
        System.out.println("a == b: " + (a == b));           // false (different objects)
        System.out.println("a.equals(b): " + a.equals(b));   // true (same content)

        // ============ String pool gotcha ============
        // String literals are interned, so == can look "true" and mislead you
        String c = "hello";
        String d = "hello";
        System.out.println("c == d: " + (c == d));           // true (same pooled object)
        System.out.println("c.equals(d): " + c.equals(d));   // true

        // ============ Wrapper classes gotcha ============
        // Integer caches values from -128 to 127
        Integer i1 = 100;
        Integer i2 = 100;
        System.out.println("i1 == i2 (100): " + (i1 == i2)); // true (cached)

        Integer i3 = 200;
        Integer i4 = 200;
        System.out.println("i3 == i4 (200): " + (i3 == i4)); // false (not cached, different objects)
        System.out.println("i3.equals(i4): " + i3.equals(i4)); // true
    }
}