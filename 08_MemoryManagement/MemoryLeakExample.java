// Definition (detailed):
// Memory leaks occur when references to unused objects are unintentionally retained (caches, listeners). They prevent GC and cause OOMs.
// Use weak references, clear caches, and watch long-lived static containers to avoid leaks.
//
// Example (simple leak pattern):
import java.util.*;
public class MemoryLeakExample { public static void main(String[] args){ List<Object> list = new ArrayList<>(); for(int i=0;i<10;i++) list.add(new Object()); System.out.println(list.size()); } }
/* Expected Output:
10
*/