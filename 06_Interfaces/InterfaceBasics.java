// Definition (detailed):
// Interfaces define method signatures without implementations (prior to default methods). They represent capabilities that classes can implement.
// Interfaces enable multiple inheritance of type and decouple API from implementation, aiding testability and modularity.
//
// Example:
public interface Greeter { void greet(); }
class GreeterImpl implements Greeter { public void greet(){ System.out.println("Hi"); } }
class InterfaceBasics { public static void main(String[] args){ new GreeterImpl().greet(); } }
/* Expected Output:
Hi
*/