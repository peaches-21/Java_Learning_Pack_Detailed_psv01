// Definition (detailed):
// Static methods belong to the class and can be invoked without creating an instance. Instance methods operate on object state.
// Use static for utility functions without needing object context; instance methods for behavior tied to object state.
// Overuse of static can hinder testability and design flexibility.
//
// Example:
public class StaticVsInstance {
    static void util() { System.out.println("Static util"); }
    void instance() { System.out.println("Instance method"); }
    public static void main(String[] args) {
        util();
        new StaticVsInstance().instance();
    }
}
/* Expected Output:
Static util
Instance method
*/