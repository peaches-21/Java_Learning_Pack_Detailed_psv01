// Definition (detailed):
// Polymorphism allows objects to be treated as instances of their base types while invoking overridden behaviors at runtime.
// It enables flexible code that depends on abstractions rather than concrete types and supports runtime extensibility.
//
// Example:
public class Polymorphism {
    static class Base { void show(){System.out.println("Base");} }
    static class Derived extends Base { void show(){System.out.println("Derived");} }
    public static void main(String[] args){ Base b = new Derived(); b.show(); }
}
/* Expected Output:
Derived
*/