// Definition (detailed):
// A functional interface has a single abstract method and can be the target of lambda expressions.
// It is annotated with @FunctionalInterface for clarity but not required. Functional interfaces simplify passing behavior.
//
// Example:
import java.util.function.*;
public class FunctionalInterface { public static void main(String[] args){ Runnable r = ()->System.out.println("run"); r.run(); } }
/* Expected Output:
run
*/