// Definition (detailed):
// Java uses automatic memory management via the JVM's garbage collector. Objects are allocated on the heap and reclaimed when unreachable.
// Understanding allocation, reachability, and GC triggers helps design memory-efficient applications.
//
// Example:
public class MemoryIntro { public static void main(String[] args){ Object o = new Object(); o = null; System.gc(); System.out.println("Invoked GC (no guarantee of collection)"); } }
/* Expected Output:
Invoked GC (no guarantee of collection)
*/