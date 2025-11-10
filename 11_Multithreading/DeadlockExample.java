// Definition (detailed):
// Deadlock occurs when threads wait on locks held by each other creating cyclic dependency. Avoid by lock ordering or timeouts.
// Deadlocks are notoriously hard to reproduce; design to minimize lock contention and prefer higher-level abstractions.
//
// Example (illustrative - may hang if run):
public class DeadlockExample { public static void main(String[] args){ final Object a=new Object(), b=new Object(); Thread t1=new Thread(()->{ synchronized(a){ try{ Thread.sleep(50);}catch(Exception e){} synchronized(b){} } }); Thread t2=new Thread(()->{ synchronized(b){ try{ Thread.sleep(50);}catch(Exception e){} synchronized(a){} } }); t1.start(); t2.start(); } }
/* Expected Output:
(Program may deadlock)
*/