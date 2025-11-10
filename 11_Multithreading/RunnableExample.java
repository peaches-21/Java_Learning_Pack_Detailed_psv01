// Definition (detailed):
// Runnable encapsulates a task to be executed by a thread. Separating task (Runnable) and executor (Thread) improves design.
// Use Executors framework for robust thread pool management in real applications.
//
// Example:
public class RunnableExample { public static void main(String[] args){ Runnable r=()->System.out.println("run"); new Thread(r).start(); } }
/* Expected Output:
run
*/