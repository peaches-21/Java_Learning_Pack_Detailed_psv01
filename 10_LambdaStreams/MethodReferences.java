// Definition (detailed):
// Method references are compact lambda expressions referring to existing methods (Class::method). They improve readability.
// Useful when the lambda merely calls an existing method without additional logic.
//
// Example:
import java.util.*;
public class MethodReferences { public static void main(String[] args){ List<String> l=Arrays.asList("a","b"); l.forEach(System.out::println); } }
/* Expected Output:
a
b
*/