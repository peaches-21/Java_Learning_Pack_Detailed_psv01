// Definition (detailed):
// Garbage collectors reclaim unreachable objects. Different algorithms and collectors (G1, CMS, Serial) suit different workloads.
// Tune GC only when necessary; prefer writing memory-friendly code and using profilers to identify real issues.
//
// Example:
public class GarbageCollection { public static void main(String[] args){ for(int i=0;i<1000;i++) new Object(); System.out.println("Allocated many objects"); } }
/* Expected Output:
Allocated many objects
*/