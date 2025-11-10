// Definition (detailed):
// Exception chaining preserves the original cause when rethrowing exceptions, aiding diagnosis. Use constructors that accept Throwable cause.
// Chaining provides context while maintaining root cause visibility.
//
// Example:
public class ChainedException { public static void main(String[] args){ try{ try{ Integer.parseInt("x"); } catch(Exception e){ throw new RuntimeException("wrap", e); } } catch(RuntimeException e){ System.out.println(e.getCause()); } } }
/* Expected Output:
java.lang.NumberFormatException: For input string: "x"
*/