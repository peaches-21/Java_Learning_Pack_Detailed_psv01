// Definition (detailed):
// try-catch-finally allows handling exceptions and ensuring cleanup in finally. Multiple catch blocks handle specific exception types.
// Use finally (or try-with-resources) to release resources reliably.
//
// Example:
public class TryCatchFinally { public static void main(String[] args){ try{ int x = Integer.parseInt("notint"); } catch(NumberFormatException e){ System.out.println("Format error"); } finally{ System.out.println("Finally executes"); } } }
/* Expected Output:
Format error
Finally executes
*/