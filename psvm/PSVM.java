void main() {

    public static void main() {
//        🔹 public
//            Access modifier
//            Means the method/class can be accessed from anywhere
//            public class Main {}
//
//        👉 If main() is not public, JVM cannot access it.
//
//        🔹 static
//                Belongs to the class, not an object
//                You don’t need to create an object to use it
//                static void show() {}
//
//        👉 JVM calls main() without creating an object, so it must be static.
//
//        🔹 void
//                Return type
//                Means the method does not return anything
//                void print() {
//                    System.out.println("Hello");
//                }
//
//        👉 main() does not return any value → so it's void
//
//        🔹 main
//                Entry point of the program
//                JVM starts execution from this method
//                public static void main(String[] args)
//
//        👉 Without main(), Java program won’t run.
//
//        🔹 String[] args
//
//                (you didn’t ask explicitly but important)
//
//                Used to pass command-line arguments
//                java Main hello
//
//        👉 "hello" goes into args
//
//        🔹 private
//                Access modifier
//                Can be accessed only inside the same class
//                private int balance;
//
//        👉 Used for data hiding (Encapsulation)
//
//        🔥 Putting it all together:
//                public class Main {
//                    public static void main(String[] args) {
//                        System.out.println("Hello World");
//                    }
//                }
//                Meaning in one line:
//                public → accessible everywhere
//                static → no object needed
//                void → returns nothing
//                main → starting point of program
    }
}