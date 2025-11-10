// Definition (detailed):
// Stack stores primitive local variables and references for method calls; heap stores object instances and arrays.
// Stack frames are short-lived and thread-local; heap objects live until garbage collected. Understand scope and lifetime implications.
//
// Example:
public class StackVsHeap { static class A{int x;} public static void main(String[] args){ int v=1; A a=new A(); a.x=5; System.out.println(v+","+a.x); } }
/* Expected Output:
1,5
*/