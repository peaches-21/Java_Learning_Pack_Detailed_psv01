// Definition (detailed):
// Interfaces can be nested inside classes or interfaces. Nested interfaces group related contracts and influence scoping.
// Use nested interfaces for callbacks or when the interface is tightly coupled to the enclosing type.
//
// Example:
public class NestedInterface { interface Callback { void call(); } static class C implements Callback{ public void call(){System.out.println("called");} } public static void main(String[] args){ new C().call(); } }
/* Expected Output:
called
*/