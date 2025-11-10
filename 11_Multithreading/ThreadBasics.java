// Definition (detailed):
// Threads allow concurrent execution paths within a process. Create threads by extending Thread or implementing Runnable.
// Thread coordination and lifecycle management are core concerns in multithreaded programming.
//
// Example:
public class ThreadBasics { public static void main(String[] args){ Thread t=new Thread(()->{ for(int i=0;i<3;i++) System.out.println("thread:"+i); }); t.start(); try{ t.join(); } catch(InterruptedException e){} System.out.println("Main done"); } }
/* Expected Output:
thread:0
thread:1
thread:2
Main done
*/