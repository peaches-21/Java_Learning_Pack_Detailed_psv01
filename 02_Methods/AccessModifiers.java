// Definition (detailed):
// Access modifiers (public, private, protected, default) control visibility of classes, methods, and fields.
// public: accessible anywhere; private: accessible only within the declaring class; protected: accessible in package and subclasses.
// Proper encapsulation hides internal representation and exposes a minimal public API for safe use.
//
// Example:
public class AccessModifiers {
    private int secret = 42;
    public int getSecret(){ return secret; }
    public static void main(String[] args){ System.out.println(new AccessModifiers().getSecret()); }
}
/* Expected Output:
42
*/