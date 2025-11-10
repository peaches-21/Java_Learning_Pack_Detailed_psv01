// Definition (detailed):
// Strings are immutable sequences of characters represented by java.lang.String. Operations that transform strings produce new instances.
// Immutability simplifies reasoning and thread-safety but can be inefficient for repeated concatenation; use StringBuilder for mutability.
//
// Example:
public class StringsIntro {
    public static void main(String[] args){
        String s = "hello";
        System.out.println(s.toUpperCase());
    }
}
/* Expected Output:
HELLO
*/